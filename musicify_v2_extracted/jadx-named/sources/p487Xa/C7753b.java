package p487Xa;

import ai.C8535l;
import ai.C8543t;
import ai.C8544u;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.utils.C15588t0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p388Sa.C5807l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Xa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7753b {

    /* JADX INFO: renamed from: a */
    public final SocialBadgingViewModel f26453a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f26454b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f26455c;

    /* JADX INFO: renamed from: d */
    public final C8543t f26456d;

    /* JADX INFO: renamed from: Xa.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C7753b c7753b = (C7753b) this.receiver;
            c7753b.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = c7753b.f26454b;
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                Set set = (Set) c7753b.f26455c.remove((String) it.next());
                if (set != null) {
                    linkedHashSet.addAll(set);
                }
            }
            linkedHashSet2.clear();
            while (!linkedHashSet.isEmpty()) {
                List listM14420G0 = C10083v.m14420G0(linkedHashSet, 10);
                linkedHashSet.removeAll(listM14420G0);
                c7753b.f26453a.lookupSocialProfiles(listM14420G0);
            }
            return Unit.f64582a;
        }
    }

    public C7753b(InterfaceC9131C interfaceC9131C, SocialBadgingViewModel mSocialBadgingViewModel) {
        C19981l.m26525g(mSocialBadgingViewModel, "mSocialBadgingViewModel");
        this.f26453a = mSocialBadgingViewModel;
        this.f26454b = new LinkedHashSet();
        this.f26455c = new LinkedHashMap();
        this.f26456d = C8535l.m11031b(new C7752a(interfaceC9131C, 0, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m10231a(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        entity.getTitle();
        if (this.f26455c.containsKey(entity.getId()) && this.f26454b.add(entity.getId())) {
            entity.getTitle();
            ((InterfaceC21222a) this.f26456d.getValue()).invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX INFO: renamed from: b */
    public final List<C8544u<String, String, String>> m10232b(MediaEntity entity, Map<String, ? extends List<C15588t0<String, SocialProfile>>> map) {
        SocialProfile socialProfile;
        List<C15588t0<String, SocialProfile>> list;
        C19981l.m26525g(entity, "entity");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String id2 = entity.getId();
        C8543t c8543tM11031b = C8535l.m11031b(new C5807l(3));
        List<C8544u<String, String, String>> list2 = null;
        boolean z10 = false;
        if (map != null && (list = map.get(id2)) != null) {
            Iterator<T> it = list.iterator();
            socialProfile = null;
            while (true) {
                if (it.hasNext()) {
                    C15588t0 c15588t0 = (C15588t0) it.next();
                    SocialProfile socialProfile2 = (SocialProfile) c15588t0.f52819b;
                    if (socialProfile2 != null) {
                        String imageUrl = socialProfile2.getImageUrl();
                        if (imageUrl == null || !(!C1708A.m2860Q(imageUrl))) {
                            socialProfile = socialProfile2;
                        } else {
                            ((List) c8543tM11031b.getValue()).add(new C8544u(null, socialProfile2.getImageUrl(), socialProfile2.getArtworkBGColor()));
                            if (((List) c8543tM11031b.getValue()).size() == 3) {
                                list2 = (List) c8543tM11031b.getValue();
                            }
                        }
                    } else {
                        F f10 = c15588t0.f52818a;
                        if (linkedHashSet.add(f10)) {
                            Objects.toString(f10);
                        }
                        z10 = true;
                    }
                }
                if (!linkedHashSet.isEmpty()) {
                    this.f26455c.put(entity.getId(), linkedHashSet);
                }
                linkedHashSet.size();
                entity.getTitle();
                return list2;
            }
        }
        socialProfile = null;
        if (socialProfile != null && ((List) c8543tM11031b.getValue()).size() < 3) {
            ((List) c8543tM11031b.getValue()).add(new C8544u(socialProfile.getTitle(), socialProfile.getImageUrl(), socialProfile.getArtworkBGColor()));
        }
        if (c8543tM11031b.isInitialized() || z10) {
            list2 = (List) c8543tM11031b.getValue();
        }
        if (!linkedHashSet.isEmpty()) {
            this.f26455c.put(entity.getId(), linkedHashSet);
        }
        linkedHashSet.size();
        entity.getTitle();
        return list2;
    }
}
