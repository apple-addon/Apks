package ma;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.R;
import com.apple.android.music.common.coil.C11828f;
import com.apple.android.music.provider.WidgetImageProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p035Bd.C0354c;
import p292Nj.InterfaceC4052G;
import p405T7.C6365d;
import p483X5.InterfaceC7668g;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p746l6.C20129b;
import p775n6.C20753b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ma.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.provider.WidgetImageProvider$openCoilImage$1", m24904f = "WidgetImageProvider.kt", m24905l = {120}, m24906m = "invokeSuspend")
public final class C20600a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public ParcelFileDescriptor.AutoCloseOutputStream f66830a;

    /* JADX INFO: renamed from: b */
    public ParcelFileDescriptor.AutoCloseOutputStream f66831b;

    /* JADX INFO: renamed from: c */
    public int f66832c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ParcelFileDescriptor f66833d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f66834e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f66835f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f66836g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f66837h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f66838j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f66839k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20600a(ParcelFileDescriptor parcelFileDescriptor, String str, float f10, boolean z10, float f11, Context context, int i10, Continuation<? super C20600a> continuation) {
        super(2, continuation);
        this.f66833d = parcelFileDescriptor;
        this.f66834e = str;
        this.f66835f = f10;
        this.f66836g = z10;
        this.f66837h = f11;
        this.f66838j = context;
        this.f66839k = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20600a(this.f66833d, this.f66834e, this.f66835f, this.f66836g, this.f66837h, this.f66838j, this.f66839k, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20600a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66832c;
        ParcelFileDescriptor parcelFileDescriptor = this.f66833d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream3 = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                float f10 = this.f66835f;
                boolean z10 = this.f66836g;
                float f11 = this.f66837h;
                Context context = this.f66838j;
                String str = this.f66834e;
                int i11 = this.f66839k;
                try {
                    ArrayList arrayList = new ArrayList();
                    if (f10 > 0.0f) {
                        arrayList.add(new C20129b(f10, f10, f10, f10));
                    }
                    if (z10) {
                        arrayList.add(new C6365d(f10, f11, context.getColor(R.color.appwidget_image_outline_color)));
                    }
                    C19102g.a aVar = new C19102g.a(context);
                    aVar.f61181c = str;
                    aVar.m25314e(i11, i11);
                    if (!arrayList.isEmpty()) {
                        aVar.f61185g = C20753b.m27344a(arrayList);
                    }
                    aVar.f61190l = Boolean.FALSE;
                    C19102g c19102gM25311a = aVar.m25311a();
                    InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
                    this.f66830a = autoCloseOutputStream3;
                    this.f66831b = autoCloseOutputStream3;
                    this.f66832c = 1;
                    Object objMo10205b = interfaceC7668gM16014a.mo10205b(c19102gM25311a, this);
                    if (objMo10205b == enumC18475a) {
                        return enumC18475a;
                    }
                    autoCloseOutputStream2 = autoCloseOutputStream3;
                    obj = objMo10205b;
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
                autoCloseOutputStream2 = this.f66831b;
                autoCloseOutputStream = this.f66830a;
                try {
                    C8541r.m11034b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        throw th2;
                    } catch (Throwable th5) {
                        C0354c.m563g(autoCloseOutputStream, th2);
                        throw th5;
                    }
                }
            }
            Drawable drawableMo25307a = ((AbstractC19103h) obj).mo25307a();
            BitmapDrawable bitmapDrawable = drawableMo25307a instanceof BitmapDrawable ? (BitmapDrawable) drawableMo25307a : null;
            Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
            if (bitmap == null) {
                int i12 = WidgetImageProvider.f49251b;
            }
            if (bitmap != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, autoCloseOutputStream2);
            }
            C0354c.m563g(autoCloseOutputStream, null);
        } catch (Exception unused) {
            int i13 = WidgetImageProvider.f49251b;
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused2) {
            }
        }
        return Unit.f64582a;
    }
}
