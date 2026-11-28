package p195J3;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import java.io.PrintWriter;
import p047C3.C0549w;
import p419U0.C6544d;
import p985z1.InterfaceC25657O;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2462J implements C0549w.a, ExtractorsFactory, InterfaceC25657O {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7959a;

    public /* synthetic */ C2462J(int i10) {
        this.f7959a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m3877b(int i10, int i11, int i12, int i13) {
        return ((i10 / i11) * i12) + i13;
    }

    /* JADX INFO: renamed from: c */
    public static String m3878c(char c10, String str, String str2) {
        return str + str2 + c10;
    }

    /* JADX INFO: renamed from: d */
    public static void m3879d(StringBuilder sb2, String str, String str2, PrintWriter printWriter) {
        sb2.append(str);
        sb2.append(str2);
        printWriter.println(sb2.toString());
    }

    @Override // p985z1.InterfaceC25657O
    /* JADX INFO: renamed from: a */
    public boolean mo3880a(C6544d c6544d, C6544d c6544d2) {
        return c6544d.m8827i(c6544d2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        switch (this.f7959a) {
            case 1:
                return AmrExtractor.lambda$static$0();
            default:
                return OggExtractor.lambda$static$0();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2462J(InterfaceC2489b.a aVar, InterfaceC25705F.a aVar2) {
        this.f7959a = 0;
    }
}
