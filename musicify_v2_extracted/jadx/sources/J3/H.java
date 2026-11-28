package J3;

import C3.C1004w;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements C1004w.a, Dh.c, ExtractorsFactory {
    public static void a(String str, String str2, String str3, PrintWriter printWriter) {
        printWriter.println(str + str2 + str3);
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        return LibraryQueryHelper.lambda$isLibraryEmpty$0((Boolean) obj, (Boolean) obj2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo2createExtractors() {
        return FragmentedMp4Extractor.lambda$static$0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
