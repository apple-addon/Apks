package p170I;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.playback.MediaSessionConstants;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0761p;
import p234L0.C3419l;
import p295O1.C4296j;
import p298O4.C4360Q;
import p298O4.C4390w;
import p723k0.C19631a;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2103d1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6795a;

    public /* synthetic */ C2103d1(int i10) {
        this.f6795a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6795a) {
            case 0:
                C2137p c2137p = (C2137p) obj;
                return new C4296j((((long) Math.round(c2137p.f6880b)) & 4294967295L) | (((long) Math.round(c2137p.f6879a)) << 32));
            case 1:
                return new C3419l((Map<Object, Map<String, List<Object>>>) obj);
            case 2:
                View it = (View) obj;
                C19981l.m26525g(it, "it");
                C4360Q.f14881a.getClass();
                Object tag = it.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    return (C4390w) ((WeakReference) tag).get();
                }
                if (tag instanceof C4390w) {
                    return (C4390w) tag;
                }
                return null;
            case 3:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 4:
                ContentArtDancingBarView view = (ContentArtDancingBarView) obj;
                C19981l.m26525g(view, "view");
                view.setPlaying(true);
                return Unit.f64582a;
            case 5:
                return EmojiGroupDao_Impl.resetAutoIncrementNumber$lambda$6("DELETE FROM sqlite_sequence WHERE name='emoji_group'", (InterfaceC21050a) obj);
            case 6:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 2);
                return Unit.f64582a;
            case 7:
                ((C19631a) obj).m26199e(null);
                return Unit.f64582a;
            case 8:
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C0761p(((Integer) obj).intValue());
        }
    }
}
