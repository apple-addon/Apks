package S;

import Z2.C2756h;
import android.content.Context;
import android.widget.ImageView;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.mediaservices.amsuikit.utils.HTTPResourceTypeKt;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18904a;

    public /* synthetic */ z1(int i10) {
        this.f18904a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18904a) {
            case 0:
                return ((w1) obj).f18871e;
            case 1:
                return Boolean.valueOf(!(((X2.s.b) obj) instanceof C2756h));
            case 2:
                Pair it = (Pair) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return (String) it.getFirst();
            case 3:
                return Unit.f62964a;
            case 4:
                return MediaLibraryFacadeHolder.queryArtworkForItems$lambda$0((Throwable) obj);
            case 5:
                return HTTPResourceTypeKt.extractResourceType$lambda$2((String) obj);
            case 6:
                return Headers.toString$lambda$6((Pair) obj);
            case 7:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                return imageView;
            default:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
        }
    }
}
