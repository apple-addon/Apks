package Ua;

import Ta.EnumC2380e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.apple.android.music.R;
import com.google.android.renderscript.Toolkit;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22273a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22277e;

    public /* synthetic */ E(EnumC2380e enumC2380e, Map map, Context context, int i10) {
        this.f22275c = enumC2380e;
        this.f22276d = map;
        this.f22277e = context;
        this.f22274b = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10;
        Object obj = this.f22277e;
        Object obj2 = this.f22276d;
        int i11 = this.f22274b;
        Object obj3 = this.f22275c;
        switch (this.f22273a) {
            case 0:
                int i12 = F.g.f22306a[((EnumC2380e) obj3).ordinal()];
                if (i12 == 1 || i12 == 2) {
                    i10 = R.drawable.fallback_generation_shader_asset;
                } else {
                    if (i12 != 3 && i12 != 4) {
                        throw new p020ai.n();
                    }
                    i10 = R.drawable.fallback_shader_asset;
                }
                Integer numValueOf = Integer.valueOf(i10);
                Map map = (Map) obj2;
                Object objB = map.get(numValueOf);
                if (objB == null) {
                    Resources resources = ((Context) obj).getResources();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 21;
                    Unit unit = Unit.f62964a;
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i10, options);
                    kotlin.jvm.internal.l.d(bitmapDecodeResource);
                    p506z0.T t9 = X.f22387a;
                    objB = Toolkit.b(Toolkit.a(Toolkit.f55374a, bitmapDecodeResource, 25), i11, i11);
                    map.put(numValueOf, objB);
                }
                return (Bitmap) objB;
            default:
                ((p069d1.a) obj3).a(0);
                ((p308oi.p) obj2).invoke(Integer.valueOf(i11), (List) obj);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ E(p069d1.a aVar, p308oi.p pVar, int i10, List list) {
        this.f22275c = aVar;
        this.f22276d = pVar;
        this.f22274b = i10;
        this.f22277e = list;
    }
}
