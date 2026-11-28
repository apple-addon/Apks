package Yb;

import E1.M;
import I.C1260q0;
import Zb.n;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import p020ai.k;
import p020ai.l;
import p042bi.G;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00068\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001d¨\u0006&"}, d2 = {"LYb/i;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "", "hasUberForPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "indexInShelf", "", "entities", "Landroid/os/Bundle;", "extras", "", "onLockupClicked", "(ILjava/util/List;Landroid/os/Bundle;)V", "onLockupLongClicked", "hasDarkHeader", "Z", "getHasDarkHeader", "()Z", "setHasDarkHeader", "(Z)V", "LZb/g;", "mixedContentLockupFactory", "LZb/g;", "getMixedContentLockupFactory", "()LZb/g;", "Lcom/apple/android/music/common/t0;", "viewController$delegate", "Lai/k;", "getViewController", "()Lcom/apple/android/music/common/t0;", "viewController", "getLockupFactory", "lockupFactory", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class i extends f {
    public static final int $stable = 8;
    private boolean hasDarkHeader;
    private final Zb.g mixedContentLockupFactory = new n();

    /* JADX INFO: renamed from: viewController$delegate, reason: from kotlin metadata */
    private final k viewController = l.b(new C1260q0(this, 2));

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f26940a = C4609h0.e(ClickEvent.ClickTargetType.values());
    }

    public static /* synthetic */ void onLockupClicked$default(i iVar, int i10, List list, Bundle bundle, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLockupClicked");
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        iVar.onLockupClicked(i10, list, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3492t0 viewController_delegate$lambda$0(i iVar) {
        Context contextRequireContext = iVar.requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        return new C3492t0(contextRequireContext, null);
    }

    public boolean getHasDarkHeader() {
        return this.hasDarkHeader;
    }

    public abstract Zb.g getLockupFactory();

    public Zb.g getMixedContentLockupFactory() {
        return this.mixedContentLockupFactory;
    }

    public final C3492t0 getViewController() {
        return (C3492t0) this.viewController.getValue();
    }

    public boolean hasUberForPage(MediaEntity entity) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    public void onLockupClicked(int indexInShelf, List<? extends MediaEntity> entities, Bundle extras) {
        ClickEvent.ClickTargetType clickTargetType;
        String string;
        Pair pair;
        kotlin.jvm.internal.l.g(entities, "entities");
        String string2 = extras != null ? extras.getString("KEY_RELATIONSHIP_TITLE") : null;
        getViewController().f41698e = com.apple.android.music.metrics.c.e(extras != null ? extras.getInt("KEY_SHELF_INDEX") : 0, string2);
        MediaEntity mediaEntity = entities.get(indexInShelf);
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("KEY_ITEM_TARGET_TYPE_ORDINAL", -1)) : null;
        if (numValueOf != null) {
            p169hi.b bVar = a.f26940a;
            if (o.r(bVar).g(numValueOf.intValue())) {
                clickTargetType = (ClickEvent.ClickTargetType) bVar.get(numValueOf.intValue());
            } else {
                clickTargetType = null;
            }
        } else {
            clickTargetType = null;
        }
        if (kotlin.jvm.internal.l.c(mediaEntity.getType(), Type.SONGS.getType()) && clickTargetType != null) {
            p318p7.a aVar = new p318p7.a((MediaEntity[]) entities.toArray(new MediaEntity[0]), null, null);
            CollectionItemView itemAtIndex = aVar.getItemAtIndex(indexInShelf);
            String targetName = clickTargetType.getTargetName();
            String string3 = extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
            ArrayList arrayListM = getViewController().M(itemAtIndex, indexInShelf, targetName, string3);
            CollectionItemView itemAtIndex2 = aVar.getItemAtIndex(indexInShelf);
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            L0.v(aVar, itemAtIndex2, contextRequireContext, string3, arrayListM, new android.util.Pair("sectionName", string2));
            return;
        }
        HashMap map = new HashMap();
        if (clickTargetType != null) {
            map.put(Integer.valueOf(R.id.metrics_target_type), clickTargetType);
        }
        map.put(Integer.valueOf(R.id.metrics_position_index), Integer.valueOf(indexInShelf));
        if (extras != null && (pair = (Pair) ExtensionsKt.l(extras, "key_action_detail_override", Pair.class)) != null && (pair.getFirst() instanceof String) && (pair.getSecond() == null || (pair.getSecond() instanceof String))) {
            map.put(Integer.valueOf(R.id.metrics_action_detail), pair);
        }
        if (extras != null && (string = extras.getString("ARGS_METRICS_TARGET_ID")) != null) {
            map.put(Integer.valueOf(R.id.metrics_target_id), string);
        }
        map.put(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(this)));
        getViewController().D0(mediaEntity, map, indexInShelf, extras);
    }

    public void onLockupLongClicked(int indexInShelf, List<? extends MediaEntity> entities, Bundle extras) {
        kotlin.jvm.internal.l.g(entities, "entities");
        getViewController().E0(entities.get(indexInShelf), G.o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(this)))), indexInShelf, extras);
    }

    public void setHasDarkHeader(boolean z10) {
        this.hasDarkHeader = z10;
    }
}
