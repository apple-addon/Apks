package J3;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.n4;
import K3.InterfaceC1606i;
import Ve.InterfaceC2603f;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import java.io.File;
import org.bytedeco.javacpp.indexer.Indexer;
import p338q8.We;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements C1004w.a, InterfaceC0997o, androidx.media3.exoplayer.drm.k.b, Dh.c, com.airbnb.epoxy.g0, Id3Decoder.FramePredicate, InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7868a;

    public /* synthetic */ G(int i10) {
        this.f7868a = i10;
    }

    public static long a(long j10, long j11, long j12, long j13) {
        return (Indexer.checkIndex(j10, j11) * j12) + j13;
    }

    public static String b(File file, String str) {
        return str + file;
    }

    public static StringBuilder c(String str, int i10, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i10);
        sb2.append(str4);
        return sb2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).seekToDefaultPosition();
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        return LibraryQueryHelper.lambda$isRecentlyAddedEmpty$1((Boolean) obj, (Boolean) obj2);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        ViewDataBinding viewDataBinding = ((AbstractC3235l.a) obj).f37500a;
        We we2 = viewDataBinding instanceof We ? (We) viewDataBinding : null;
        if (we2 != null) {
            View view = we2.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(0);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return Mp3Extractor.lambda$static$1(i10, i11, i12, i13, i14);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f7868a) {
            case 0:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((InterfaceC1606i.e) obj).a();
                break;
        }
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        ConcertHubLocationViewModel.getCurrentLocation$lambda$5(exc);
    }

    public /* synthetic */ G(InterfaceC1328b.a aVar, long j10) {
        this.f7868a = 0;
    }

    @Override // androidx.media3.exoplayer.drm.k.b
    public void release() {
    }
}
