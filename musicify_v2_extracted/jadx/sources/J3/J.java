package J3;

import C3.C1004w;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements C1004w.a, ExtractorsFactory, p507z1.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7870a;

    public /* synthetic */ J(int i10) {
        this.f7870a = i10;
    }

    public static int b(int i10, int i11, int i12, int i13) {
        return ((i10 / i11) * i12) + i13;
    }

    public static String c(char c10, String str, String str2) {
        return str + str2 + c10;
    }

    public static void d(StringBuilder sb2, String str, String str2, PrintWriter printWriter) {
        sb2.append(str);
        sb2.append(str2);
        printWriter.println(sb2.toString());
    }

    @Override // p507z1.O
    public boolean a(U0.d dVar, U0.d dVar2) {
        return dVar.i(dVar2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        switch (this.f7870a) {
            case 1:
                return AmrExtractor.lambda$static$0();
            default:
                return OggExtractor.lambda$static$0();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ J(InterfaceC1328b.a aVar, z3.F.a aVar2) {
        this.f7870a = 0;
    }
}
