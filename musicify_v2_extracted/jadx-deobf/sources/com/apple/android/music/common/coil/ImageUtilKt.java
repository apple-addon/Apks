package com.apple.android.music.common.coil;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2150t0;
import p234L0.C3411d;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p388Sa.C5764A;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p787o2.C21041b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21845c;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageUtilKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        if (r0 == r3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        if (r0 == r3) goto L25;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m16008a(Context context, int i10, int i11, List list, AbstractC18775c abstractC18775c) {
        C11831i c11831i;
        int i12;
        int i13;
        Context context2;
        if (abstractC18775c instanceof C11831i) {
            c11831i = (C11831i) abstractC18775c;
            int i14 = c11831i.f42585e;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c11831i.f42585e = i14 - Integer.MIN_VALUE;
            } else {
                c11831i = new C11831i(abstractC18775c);
            }
        } else {
            c11831i = new C11831i(abstractC18775c);
        }
        Object objM6224f = c11831i.f42584d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = c11831i.f42585e;
        if (i15 == 0) {
            C8541r.m11034b(objM6224f);
            if (list.size() < 4) {
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C11832j c11832j = new C11832j(i10, i11, context, list, null);
                context2 = context;
                c11831i.f42581a = context2;
                c11831i.f42585e = 1;
                objM6224f = C4101g.m6224f(executorC7857b, c11832j, c11831i);
            } else {
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                i12 = i10;
                i13 = i11;
                C11833k c11833k = new C11833k(i12, i13, context, list, null);
                c11831i.f42582b = i12;
                c11831i.f42583c = i13;
                c11831i.f42585e = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c11833k, c11831i);
            }
            return enumC18475a;
        }
        if (i15 == 1) {
            Context context3 = c11831i.f42581a;
            C8541r.m11034b(objM6224f);
            context2 = context3;
            return m16010c(context2, (Drawable) objM6224f);
        }
        if (i15 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i16 = c11831i.f42583c;
        int i17 = c11831i.f42582b;
        C8541r.m11034b(objM6224f);
        i12 = i17;
        i13 = i16;
        List list2 = (List) objM6224f;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable drawable = (Drawable) list2.get(0);
        if (drawable != null) {
            int i18 = i12 / 2;
            int i19 = i13 / 2;
            canvas.drawBitmap(C21041b.m27805a(drawable, i18, i19, config), (Rect) null, new Rect(0, 0, i18, i19), (Paint) null);
        }
        Drawable drawable2 = (Drawable) list2.get(1);
        if (drawable2 != null) {
            int i20 = i12 / 2;
            int i21 = i13 / 2;
            canvas.drawBitmap(C21041b.m27805a(drawable2, i20, i21, config), (Rect) null, new Rect(i20, 0, i12, i21), (Paint) null);
        }
        Drawable drawable3 = (Drawable) list2.get(2);
        if (drawable3 != null) {
            int i22 = i12 / 2;
            int i23 = i13 / 2;
            canvas.drawBitmap(C21041b.m27805a(drawable3, i22, i23, config), (Rect) null, new Rect(0, i23, i22, i13), (Paint) null);
        }
        Drawable drawable4 = (Drawable) list2.get(3);
        if (drawable4 != null) {
            int i24 = i12 / 2;
            int i25 = i13 / 2;
            canvas.drawBitmap(C21041b.m27805a(drawable4, i24, i25, config), (Rect) null, new Rect(i24, i25, i12, i13), (Paint) null);
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static final void m16009b(final Context context, final MediaEntity mediaEntity, final InterfaceC25623t0 bitmap, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11 = 4;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(bitmap, "bitmap");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1298645191);
        int i12 = (c25613qMo31819i.mo31797C(context) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(mediaEntity) ? 32 : 16) | (c25613qMo31819i.mo31809O(bitmap) ? 256 : 128);
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object[] objArr = {mediaEntity.getId()};
            c25613qMo31819i.mo31810P(201049838);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5764A(1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            if (((List) interfaceC25623t0.getValue()).isEmpty()) {
                c25613qMo31819i.mo31810P(1937674900);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                if (collectionItemView != null) {
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                    EnumC11551N.INSTANCE.m15830w(delegatingCollectionItemView);
                    AbstractC9138H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                    InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                    c25613qMo31819i.mo31810P(1610032914);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A2 == c26305a) {
                        objMo31795A2 = new ImageUtilKt$sam$androidx_lifecycle_Observer$0(new C2150t0(interfaceC25623t0, i11));
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    liveImageUrls.observe(interfaceC9131C, (InterfaceC9141K) objMo31795A2);
                    delegatingCollectionItemView.notifyInitialImageUrl();
                    Unit unit = Unit.f64582a;
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1938197591);
                Unit unit2 = Unit.f64582a;
                c25613qMo31819i.mo31810P(201070790);
                boolean zMo31797C = ((i12 & 896) == 256) | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C11830h(context, null, bitmap, interfaceC25623t0);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(context, mediaEntity, bitmap, i10) { // from class: com.apple.android.music.common.coil.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Context f42573a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MediaEntity f42574b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC25623t0 f42575c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(27649);
                    MediaEntity mediaEntity2 = this.f42574b;
                    InterfaceC25623t0 interfaceC25623t1 = this.f42575c;
                    ImageUtilKt.m16009b(this.f42573a, mediaEntity2, interfaceC25623t1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Bitmap m16010c(Context context, Drawable drawable) {
        C19981l.m26525g(context, "context");
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
