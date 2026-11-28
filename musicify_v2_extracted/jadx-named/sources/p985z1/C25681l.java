package p985z1;

import p106Ei.C1118N;
import p234L0.C3408a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.InterfaceC6991f0;

/* JADX INFO: renamed from: z1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25681l implements InterfaceC6991f0 {

    /* JADX INFO: renamed from: a */
    public static final C25681l f88298a = new C25681l();

    @Override // p438V0.InterfaceC6991f0
    /* JADX INFO: renamed from: a */
    public final AbstractC6974U mo4869a(long j10, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c) {
        float fM8834c = C6546f.m8834c(j10) / 2.0f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM8834c)) << 32) | (((long) Float.floatToRawIntBits(fM8834c)) & 4294967295L);
        return new AbstractC6974U.c(C1118N.m1828a(C3408a.m5300e(0L, j10), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
    }
}
