package p313Oj;

import android.os.Looper;
import p436Uj.InterfaceC6889p;

/* JADX INFO: renamed from: Oj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4534a implements InterfaceC6889p {
    @Override // p436Uj.InterfaceC6889p
    /* JADX INFO: renamed from: a */
    public final C4537d mo6850a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C4537d(C4539f.m6853a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
