package com.apple.android.music.common.coil;

import I.C1265t0;
import Sa.A;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import com.apple.android.music.common.N;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(android.content.Context r18, int r19, int r20, java.util.List r21, p150gi.c r22) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.coil.ImageUtilKt.a(android.content.Context, int, int, java.util.List, gi.c):java.lang.Object");
    }

    public static final void b(final Context context, final MediaEntity mediaEntity, final InterfaceC7000t0 bitmap, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11 = 4;
        l.g(context, "context");
        l.g(bitmap, "bitmap");
        C6994q c6994qI = interfaceC6988n.i(-1298645191);
        int i12 = (c6994qI.C(context) ? 4 : 2) | i10 | (c6994qI.C(mediaEntity) ? 32 : 16) | (c6994qI.O(bitmap) ? 256 : 128);
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object[] objArr = {mediaEntity.getId()};
            c6994qI.P(201049838);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A(1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            if (((List) interfaceC7000t0.getValue()).isEmpty()) {
                c6994qI.P(1937674900);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                if (collectionItemView != null) {
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                    N.INSTANCE.w(delegatingCollectionItemView);
                    H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                    C c10 = (C) c6994qI.y(p333q3.c.f69365a);
                    c6994qI.P(1610032914);
                    boolean zO = c6994qI.O(interfaceC7000t0);
                    Object objA2 = c6994qI.A();
                    if (zO || objA2 == c0912a) {
                        objA2 = new ImageUtilKt$sam$androidx_lifecycle_Observer$0(new C1265t0(interfaceC7000t0, i11));
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    liveImageUrls.observe(c10, (K) objA2);
                    delegatingCollectionItemView.notifyInitialImageUrl();
                    Unit unit = Unit.f62964a;
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(1938197591);
                Unit unit2 = Unit.f62964a;
                c6994qI.P(201070790);
                boolean zC = ((i12 & 896) == 256) | c6994qI.C(context) | c6994qI.O(interfaceC7000t0);
                Object objA3 = c6994qI.A();
                if (zC || objA3 == c0912a) {
                    objA3 = new h(context, null, bitmap, interfaceC7000t0);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                V.g(unit2, (p) objA3, c6994qI);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(context, mediaEntity, bitmap, i10) { // from class: com.apple.android.music.common.coil.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Context f41381a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f41382b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InterfaceC7000t0 f41383c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(27649);
                    MediaEntity mediaEntity2 = this.f41382b;
                    InterfaceC7000t0 interfaceC7000t1 = this.f41383c;
                    ImageUtilKt.b(this.f41381a, mediaEntity2, interfaceC7000t1, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final Bitmap c(Context context, Drawable drawable) {
        l.g(context, "context");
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
