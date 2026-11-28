package p418U;

import p170I.C2126l0;
import p170I.C2128m;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;

/* JADX INFO: renamed from: U.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6518d {
    /* JADX INFO: renamed from: b */
    static InterfaceC4280i m8770b(InterfaceC6518d interfaceC6518d, InterfaceC4280i interfaceC4280i) {
        long j10 = 1;
        return interfaceC6518d.mo8772c(interfaceC4280i, C2128m.m3508e(0.0f, 400.0f, null, 5), C2128m.m3508e(0.0f, 400.0f, new C4296j((j10 & 4294967295L) | (j10 << 32)), 1), C2128m.m3508e(0.0f, 400.0f, null, 5));
    }

    /* JADX INFO: renamed from: a */
    InterfaceC4280i mo8771a();

    /* JADX INFO: renamed from: d */
    InterfaceC4280i mo8773d();

    /* JADX INFO: renamed from: c */
    default InterfaceC4280i mo8772c(InterfaceC4280i interfaceC4280i, C2126l0 c2126l0, C2126l0 c2126l1, C2126l0 c2126l2) {
        return interfaceC4280i;
    }
}
