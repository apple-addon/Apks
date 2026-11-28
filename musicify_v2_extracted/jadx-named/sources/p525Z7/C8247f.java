package p525Z7;

import androidx.paging.AbstractC9320h;
import com.google.android.exoplayer2.util.Log;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: Z7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8247f extends AbstractC9320h.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8239f f28646a;

    /* JADX INFO: renamed from: b */
    public final int f28647b;

    public C8247f(InterfaceC8239f interfaceC8239f, boolean z10, int i10) {
        i10 = z10 ? i10 : Log.LOG_LEVEL_OFF;
        this.f28646a = interfaceC8239f;
        this.f28647b = i10;
    }

    @Override // androidx.paging.AbstractC9320h.b
    /* JADX INFO: renamed from: a */
    public final AbstractC9320h mo10791a() {
        InterfaceC8239f interfaceC8239f = this.f28646a;
        C8246e c8246e = new C8246e(interfaceC8239f, this.f28647b);
        c8246e.f28645g = interfaceC8239f;
        return c8246e;
    }
}
