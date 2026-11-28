package p261ma;

import Bd.c;
import Nj.G;
import T7.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.R;
import com.apple.android.music.common.coil.f;
import com.apple.android.music.provider.WidgetImageProvider;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p178i6.g;
import p178i6.h;
import p238l6.b;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.provider.WidgetImageProvider$openCoilImage$1", f = "WidgetImageProvider.kt", l = {120}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelFileDescriptor.AutoCloseOutputStream f65178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelFileDescriptor.AutoCloseOutputStream f65179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptor f65181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f65183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f65184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f65185h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f65186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f65187k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ParcelFileDescriptor parcelFileDescriptor, String str, float f10, boolean z10, float f11, Context context, int i10, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f65181d = parcelFileDescriptor;
        this.f65182e = str;
        this.f65183f = f10;
        this.f65184g = z10;
        this.f65185h = f11;
        this.f65186j = context;
        this.f65187k = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f65181d, this.f65182e, this.f65183f, this.f65184g, this.f65185h, this.f65186j, this.f65187k, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f65180c;
        ParcelFileDescriptor parcelFileDescriptor = this.f65181d;
        try {
            if (i10 == 0) {
                r.b(obj);
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream3 = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                float f10 = this.f65183f;
                boolean z10 = this.f65184g;
                float f11 = this.f65185h;
                Context context = this.f65186j;
                String str = this.f65182e;
                int i11 = this.f65187k;
                try {
                    ArrayList arrayList = new ArrayList();
                    if (f10 > 0.0f) {
                        arrayList.add(new b(f10, f10, f10, f10));
                    }
                    if (z10) {
                        arrayList.add(new d(f10, f11, context.getColor(R.color.appwidget_image_outline_color)));
                    }
                    g.a aVar2 = new g.a(context);
                    aVar2.f59616c = str;
                    aVar2.e(i11, i11);
                    if (!arrayList.isEmpty()) {
                        aVar2.f59620g = p276n6.b.a(arrayList);
                    }
                    aVar2.l = Boolean.FALSE;
                    g gVarA = aVar2.a();
                    X5.g gVarA2 = f.a();
                    this.f65178a = autoCloseOutputStream3;
                    this.f65179b = autoCloseOutputStream3;
                    this.f65180c = 1;
                    Object objB = gVarA2.b(gVarA, this);
                    if (objB == aVar) {
                        return aVar;
                    }
                    autoCloseOutputStream2 = autoCloseOutputStream3;
                    obj = objB;
                    autoCloseOutputStream = autoCloseOutputStream2;
                } catch (Throwable th3) {
                    th2 = th3;
                    autoCloseOutputStream = autoCloseOutputStream3;
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                autoCloseOutputStream2 = this.f65179b;
                autoCloseOutputStream = this.f65178a;
                try {
                    r.b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        throw th2;
                    } catch (Throwable th5) {
                        c.g(autoCloseOutputStream, th2);
                        throw th5;
                    }
                }
            }
            Drawable drawableA = ((h) obj).a();
            BitmapDrawable bitmapDrawable = drawableA instanceof BitmapDrawable ? (BitmapDrawable) drawableA : null;
            Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
            if (bitmap == null) {
                int i12 = WidgetImageProvider.f47961b;
            }
            if (bitmap != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, autoCloseOutputStream2);
            }
            c.g(autoCloseOutputStream, null);
        } catch (Exception unused) {
            int i13 = WidgetImageProvider.f47961b;
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused2) {
            }
        }
        return Unit.f62964a;
    }
}
