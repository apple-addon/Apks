package I;

import O4.C1812w;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.playback.MediaSessionConstants;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6730a;

    public /* synthetic */ d1(int i10) {
        this.f6730a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6730a) {
            case 0:
                C1257p c1257p = (C1257p) obj;
                return new O1.j((((long) Math.round(c1257p.f6815b)) & 4294967295L) | (((long) Math.round(c1257p.f6814a)) << 32));
            case 1:
                return new L0.l((Map<Object, Map<String, List<Object>>>) obj);
            case 2:
                View it = (View) obj;
                kotlin.jvm.internal.l.g(it, "it");
                O4.Q.f14693a.getClass();
                Object tag = it.getTag(R.id.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    return (C1812w) ((WeakReference) tag).get();
                }
                if (tag instanceof C1812w) {
                    return (C1812w) tag;
                }
                return null;
            case 3:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 4:
                ContentArtDancingBarView view = (ContentArtDancingBarView) obj;
                kotlin.jvm.internal.l.g(view, "view");
                view.setPlaying(true);
                return Unit.f62964a;
            case 5:
                return EmojiGroupDao_Impl.resetAutoIncrementNumber$lambda$6("DELETE FROM sqlite_sequence WHERE name='emoji_group'", (p295o5.a) obj);
            case 6:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, 2);
                return Unit.f62964a;
            case 7:
                ((p213k0.a) obj).e(null);
                return Unit.f62964a;
            case 8:
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new D1.p(((Integer) obj).intValue());
        }
    }
}
