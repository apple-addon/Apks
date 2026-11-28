package p195J3;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.indexer.Indexer;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0871c;
import p196J4.C2751n4;
import p216K3.InterfaceC3184i;
import p452Ve.InterfaceC7196f;
import p829q8.AbstractC22257We;

/* JADX INFO: renamed from: J3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2456G implements C0549w.a, InterfaceC0540o, InterfaceC9212k.b, InterfaceC0871c, InterfaceC10423g0, Id3Decoder.FramePredicate, InterfaceC7196f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7957a;

    public /* synthetic */ C2456G(int i10) {
        this.f7957a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static long m3867a(long j10, long j11, long j12, long j13) {
        return (Indexer.checkIndex(j10, j11) * j12) + j13;
    }

    /* JADX INFO: renamed from: b */
    public static String m3868b(File file, String str) {
        return str + file;
    }

    /* JADX INFO: renamed from: c */
    public static StringBuilder m3869c(String str, int i10, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i10);
        sb2.append(str4);
        return sb2;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).seekToDefaultPosition();
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        return LibraryQueryHelper.lambda$isRecentlyAddedEmpty$1((Boolean) obj, (Boolean) obj2);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        ViewDataBinding viewDataBinding = ((AbstractC10432l.a) obj).f38088a;
        AbstractC22257We abstractC22257We = viewDataBinding instanceof AbstractC22257We ? (AbstractC22257We) viewDataBinding : null;
        if (abstractC22257We != null) {
            View view = abstractC22257We.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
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

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f7957a) {
            case 0:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC3184i.e) obj).mo4953a();
                break;
        }
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        ConcertHubLocationViewModel.getCurrentLocation$lambda$5(exc);
    }

    public /* synthetic */ C2456G(InterfaceC2489b.a aVar, long j10) {
        this.f7957a = 0;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9212k.b
    public void release() {
    }
}
