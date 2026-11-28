package p808p1;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.Unit;
import p334Pj.C4677c;

/* JADX INFO: renamed from: p1.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21379B1 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4677c f69461a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21379B1(C4677c c4677c, Handler handler) {
        super(handler);
        this.f69461a = c4677c;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10, Uri uri) {
        this.f69461a.mo6950e(Unit.f64582a);
    }
}
