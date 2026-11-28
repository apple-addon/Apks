package p195J3;

import com.apple.android.music.library.model.LibraryQueryHelper;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import java.io.PrintWriter;
import p047C3.C0549w;
import p083Dh.InterfaceC0871c;

/* JADX INFO: renamed from: J3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2458H implements C0549w.a, InterfaceC0871c, ExtractorsFactory {
    /* JADX INFO: renamed from: a */
    public static void m3871a(String str, String str2, String str3, PrintWriter printWriter) {
        printWriter.println(str + str2 + str3);
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        return LibraryQueryHelper.lambda$isLibraryEmpty$0((Boolean) obj, (Boolean) obj2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return FragmentedMp4Extractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
