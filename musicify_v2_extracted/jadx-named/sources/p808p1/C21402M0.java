package p808p1;

import android.view.View;
import com.apple.android.music.library3.librarypin.C13019q;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;
import la.C20236f0;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24891m;

/* JADX INFO: renamed from: p1.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21402M0 implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final View f69503a;

    /* JADX INFO: renamed from: b */
    public final C24891m f69504b;

    /* JADX INFO: renamed from: c */
    public final int[] f69505c;

    public C21402M0(View view) {
        this.f69503a = view;
        C24891m c24891m = new C24891m(view);
        c24891m.m31044g(true);
        this.f69504b = c24891m;
        this.f69505c = new int[2];
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30943l(view, true);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: F1 */
    public final Object mo25098F1(long j10, Continuation<? super C4305s> continuation) {
        float fM6526b = C4305s.m6526b(j10) * (-1.0f);
        float fM6527c = C4305s.m6527c(j10) * (-1.0f);
        C24891m c24891m = this.f69504b;
        if (!c24891m.m31039b(fM6526b, fM6527c) && !c24891m.m31038a(C4305s.m6526b(j10) * (-1.0f), C4305s.m6527c(j10) * (-1.0f), true)) {
            j10 = 0;
        }
        return new C4305s(j10);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        if (!this.f69504b.m31045h(C13019q.m16754b(j10), (i10 == 1 ? 1 : 0) ^ 1)) {
            return 0L;
        }
        int[] iArr = this.f69505c;
        C20236f0.m26741w(0, iArr);
        int iM16760h = C13019q.m16760h(Float.intBitsToFloat((int) (j10 >> 32)));
        int iM16760h2 = C13019q.m16760h(Float.intBitsToFloat((int) (4294967295L & j10)));
        this.f69504b.m31040c(iM16760h, iM16760h2, (i10 == 1 ? 1 : 0) ^ 1, this.f69505c, null);
        return C13019q.m16755c(j10, iArr, iM16760h, iM16760h2);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (!this.f69504b.m31045h(C13019q.m16754b(j11), (i10 == 1 ? 1 : 0) ^ 1)) {
            return 0L;
        }
        int[] iArr = this.f69505c;
        C20236f0.m26741w(0, iArr);
        int iM16760h = C13019q.m16760h(Float.intBitsToFloat((int) (j11 >> 32)));
        int iM16760h2 = C13019q.m16760h(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        this.f69504b.m31041d(C13019q.m16760h(Float.intBitsToFloat((int) (j10 >> 32))), C13019q.m16760h(Float.intBitsToFloat((int) (j10 & 4294967295L))), iM16760h, iM16760h2, null, (i10 == 1 ? 1 : 0) ^ 1, this.f69505c);
        return C13019q.m16755c(j11, iArr, iM16760h, iM16760h2);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        C24891m c24891m = this.f69504b;
        if (c24891m.m31043f(0)) {
            c24891m.m31046i(0);
        }
        if (c24891m.m31043f(1)) {
            c24891m.m31046i(1);
        }
        return new C4305s(0L);
    }
}
