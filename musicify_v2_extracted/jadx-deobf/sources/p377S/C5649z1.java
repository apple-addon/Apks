package p377S;

import android.content.Context;
import android.widget.ImageView;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p480X2.InterfaceC7616s;
import p520Z2.C8121h;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: S.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5649z1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19147a;

    public /* synthetic */ C5649z1(int i10) {
        this.f19147a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19147a) {
            case 0:
                return ((C5640w1) obj).f19112e;
            case 1:
                return Boolean.valueOf(!(((InterfaceC7616s.b) obj) instanceof C8121h));
            case 2:
                Pair it = (Pair) obj;
                C19981l.m26525g(it, "it");
                return (String) it.getFirst();
            case 3:
                return Unit.f64582a;
            case 4:
                return MediaLibraryFacadeHolder.queryArtworkForItems$lambda$0((Throwable) obj);
            case 5:
                return HTTPResourceTypeKt.extractResourceType$lambda$2((String) obj);
            case 6:
                return Headers.toString$lambda$6((Pair) obj);
            case 7:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                return imageView;
            default:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
        }
    }
}
