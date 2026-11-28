package Xa;

import Gj.A;
import Sa.C2138l;
import androidx.lifecycle.C;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SocialBadgingViewModel f26104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f26105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f26106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f26107d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            b bVar = (b) this.receiver;
            bVar.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = bVar.f26105b;
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                Set set = (Set) bVar.f26106c.remove((String) it.next());
                if (set != null) {
                    linkedHashSet.addAll(set);
                }
            }
            linkedHashSet2.clear();
            while (!linkedHashSet.isEmpty()) {
                List listG0 = p042bi.v.G0(linkedHashSet, 10);
                linkedHashSet.removeAll(listG0);
                bVar.f26104a.lookupSocialProfiles(listG0);
            }
            return Unit.f62964a;
        }
    }

    public b(C c10, SocialBadgingViewModel mSocialBadgingViewModel) {
        kotlin.jvm.internal.l.g(mSocialBadgingViewModel, "mSocialBadgingViewModel");
        this.f26104a = mSocialBadgingViewModel;
        this.f26105b = new LinkedHashSet();
        this.f26106c = new LinkedHashMap();
        this.f26107d = p020ai.l.b(new Xa.a(c10, 0, this));
    }

    public final void a(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        entity.getTitle();
        if (this.f26106c.containsKey(entity.getId()) && this.f26105b.add(entity.getId())) {
            entity.getTitle();
            ((p308oi.a) this.f26107d.getValue()).invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    public final List<p020ai.u<String, String, String>> b(MediaEntity entity, Map<String, ? extends List<C4175t0<String, SocialProfile>>> map) {
        SocialProfile socialProfile;
        List<C4175t0<String, SocialProfile>> list;
        kotlin.jvm.internal.l.g(entity, "entity");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String id2 = entity.getId();
        p020ai.t tVarB = p020ai.l.b(new C2138l(3));
        List<p020ai.u<String, String, String>> list2 = null;
        boolean z10 = false;
        if (map != null && (list = map.get(id2)) != null) {
            Iterator<T> it = list.iterator();
            socialProfile = null;
            while (true) {
                if (it.hasNext()) {
                    C4175t0 c4175t0 = (C4175t0) it.next();
                    SocialProfile socialProfile2 = (SocialProfile) c4175t0.f51436b;
                    if (socialProfile2 != null) {
                        String imageUrl = socialProfile2.getImageUrl();
                        if (imageUrl == null || !(!A.Q(imageUrl))) {
                            socialProfile = socialProfile2;
                        } else {
                            ((List) tVarB.getValue()).add(new p020ai.u(null, socialProfile2.getImageUrl(), socialProfile2.getArtworkBGColor()));
                            if (((List) tVarB.getValue()).size() == 3) {
                                list2 = (List) tVarB.getValue();
                            }
                        }
                    } else {
                        F f10 = c4175t0.f51435a;
                        if (linkedHashSet.add(f10)) {
                            Objects.toString(f10);
                        }
                        z10 = true;
                    }
                }
                if (!linkedHashSet.isEmpty()) {
                    this.f26106c.put(entity.getId(), linkedHashSet);
                }
                linkedHashSet.size();
                entity.getTitle();
                return list2;
            }
        }
        socialProfile = null;
        if (socialProfile != null && ((List) tVarB.getValue()).size() < 3) {
            ((List) tVarB.getValue()).add(new p020ai.u(socialProfile.getTitle(), socialProfile.getImageUrl(), socialProfile.getArtworkBGColor()));
        }
        if (tVarB.isInitialized() || z10) {
            list2 = (List) tVarB.getValue();
        }
        if (!linkedHashSet.isEmpty()) {
            this.f26106c.put(entity.getId(), linkedHashSet);
        }
        linkedHashSet.size();
        entity.getTitle();
        return list2;
    }
}
