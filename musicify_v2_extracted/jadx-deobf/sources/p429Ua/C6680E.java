package p429Ua;

import ai.C8537n;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.apple.android.music.R;
import com.google.android.renderscript.Toolkit;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p408Ta.EnumC6405e;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25551T;

/* JADX INFO: renamed from: Ua.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6680E implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22559a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22560b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22561c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f22562d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f22563e;

    public /* synthetic */ C6680E(EnumC6405e enumC6405e, Map map, Context context, int i10) {
        this.f22561c = enumC6405e;
        this.f22562d = map;
        this.f22563e = context;
        this.f22560b = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10;
        Object obj = this.f22563e;
        Object obj2 = this.f22562d;
        int i11 = this.f22560b;
        Object obj3 = this.f22561c;
        switch (this.f22559a) {
            case 0:
                int i12 = C6681F.g.f22592a[((EnumC6405e) obj3).ordinal()];
                if (i12 == 1 || i12 == 2) {
                    i10 = R.drawable.fallback_generation_shader_asset;
                } else {
                    if (i12 != 3 && i12 != 4) {
                        throw new C8537n();
                    }
                    i10 = R.drawable.fallback_shader_asset;
                }
                Integer numValueOf = Integer.valueOf(i10);
                Map map = (Map) obj2;
                Object objM22597b = map.get(numValueOf);
                if (objM22597b == null) {
                    Resources resources = ((Context) obj).getResources();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 21;
                    Unit unit = Unit.f64582a;
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i10, options);
                    C19981l.m26522d(bitmapDecodeResource);
                    C25551T c25551t = C6698X.f22675a;
                    objM22597b = Toolkit.m22597b(Toolkit.m22596a(Toolkit.f56847a, bitmapDecodeResource, 25), i11, i11);
                    map.put(numValueOf, objM22597b);
                }
                return (Bitmap) objM22597b;
            default:
                ((InterfaceC18030a) obj3).mo24018a(0);
                ((InterfaceC21237p) obj2).invoke(Integer.valueOf(i11), (List) obj);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C6680E(InterfaceC18030a interfaceC18030a, InterfaceC21237p interfaceC21237p, int i10, List list) {
        this.f22561c = interfaceC18030a;
        this.f22562d = interfaceC21237p;
        this.f22560b = i10;
        this.f22563e = list;
    }
}
