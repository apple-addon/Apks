package p593d2;

import java.util.ArrayList;

/* JADX INFO: renamed from: d2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18044m {

    /* JADX INFO: renamed from: a */
    public AbstractC18047p f58048a;

    /* JADX INFO: renamed from: b */
    public ArrayList<AbstractC18047p> f58049b;

    /* JADX INFO: renamed from: a */
    public static long m24053a(C18037f c18037f, long j10) {
        AbstractC18047p abstractC18047p = c18037f.f58035d;
        if (abstractC18047p instanceof C18042k) {
            return j10;
        }
        ArrayList arrayList = c18037f.f58042k;
        int size = arrayList.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC18035d interfaceC18035d = (InterfaceC18035d) arrayList.get(i10);
            if (interfaceC18035d instanceof C18037f) {
                C18037f c18037f2 = (C18037f) interfaceC18035d;
                if (c18037f2.f58035d != abstractC18047p) {
                    jMin = Math.min(jMin, m24053a(c18037f2, ((long) c18037f2.f58037f) + j10));
                }
            }
        }
        if (c18037f != abstractC18047p.f58067i) {
            return jMin;
        }
        long jMo24026j = abstractC18047p.mo24026j();
        C18037f c18037f3 = abstractC18047p.f58066h;
        long j11 = j10 - jMo24026j;
        return Math.min(Math.min(jMin, m24053a(c18037f3, j11)), j11 - ((long) c18037f3.f58037f));
    }

    /* JADX INFO: renamed from: b */
    public static long m24054b(C18037f c18037f, long j10) {
        AbstractC18047p abstractC18047p = c18037f.f58035d;
        if (abstractC18047p instanceof C18042k) {
            return j10;
        }
        ArrayList arrayList = c18037f.f58042k;
        int size = arrayList.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC18035d interfaceC18035d = (InterfaceC18035d) arrayList.get(i10);
            if (interfaceC18035d instanceof C18037f) {
                C18037f c18037f2 = (C18037f) interfaceC18035d;
                if (c18037f2.f58035d != abstractC18047p) {
                    jMax = Math.max(jMax, m24054b(c18037f2, ((long) c18037f2.f58037f) + j10));
                }
            }
        }
        if (c18037f != abstractC18047p.f58066h) {
            return jMax;
        }
        long jMo24026j = abstractC18047p.mo24026j();
        C18037f c18037f3 = abstractC18047p.f58067i;
        long j11 = j10 + jMo24026j;
        return Math.max(Math.max(jMax, m24054b(c18037f3, j11)), j11 - ((long) c18037f3.f58037f));
    }
}
