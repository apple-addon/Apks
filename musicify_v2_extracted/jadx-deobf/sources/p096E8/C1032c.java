package p096E8;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import ee.C18297r;
import ee.InterfaceC18280a;
import ge.C18732b;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p030B8.C0265a;
import p052C8.C0568c;
import p052C8.C0569d;
import p052C8.C0570e;
import p052C8.C0573h;
import p074D8.C0817b;
import p074D8.C0821f;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25923i;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p129G.C1477b;
import p138G8.C1603x;
import p159H8.C1909b;
import p167Hh.C1976i;
import p230Kh.C3323d;
import p230Kh.C3333n;
import p301O7.C4406g;
import p311Oh.C4505b;
import p371Re.C5387y1;
import p371Re.EnumC5115A1;
import p475Wh.C7482a;
import p870s8.C23125g;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p922w2.C24287b;
import p928w8.C24389a;
import p928w8.C24390b;
import p928w8.C24391c;

/* JADX INFO: renamed from: E8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1032c implements InterfaceC0873e, InterfaceC18280a {

    /* JADX INFO: renamed from: a */
    public final Object f3268a;

    public /* synthetic */ C1032c(Object obj) {
        this.f3268a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static C1032c m1740a(String str) {
        return new C1032c((TextUtils.isEmpty(str) || str.length() > 1) ? EnumC5115A1.UNINITIALIZED : C5387y1.m8004e(str.charAt(0)));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C1976i c1976i;
        C0573h event = (C0573h) obj;
        C19981l.m26525g(event, "event");
        C1034e c1034e = (C1034e) this.f3268a;
        c1034e.getClass();
        Objects.toString(event.f1941a);
        switch (C1034e.a.f3286a[event.f1941a.ordinal()]) {
            case 1:
                c1034e.f3279g.m30068f();
                c1034e.f3284x.size();
                c1034e.m1746e();
                c1034e.f3274b.m29419h(event.f1944d);
                if (event.f1944d > 0) {
                    c1034e.m1745d();
                    return;
                }
                C3333n c3333nM32273h = AbstractC25923i.m32273h(c1034e.f3274b);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                C4505b c4505b = C7482a.f25398b;
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(c4505b, "scheduler is null");
                c1034e.f3272M = new C3323d(c3333nM32273h, c4505b).m32279j(C1035f.f3289a, C1434a.f4452e);
                return;
            case 2:
                BaseContentItem baseContentItem = event.f1943c;
                List<C1909b> list = event.f1942b;
                if (list.isEmpty()) {
                    return;
                }
                C1976i c1976i2 = c1034e.f3272M;
                if (c1976i2 != null) {
                    EnumC1101b.m1809a(c1976i2);
                }
                if (baseContentItem == null) {
                    c1034e.f3274b.m29416e(new C23301b(list.get(0)), new C23301b(list.get(0)));
                    return;
                } else {
                    c1034e.f3274b.m29416e(new C23301b(baseContentItem), new C23301b(list.get(0)));
                    return;
                }
            case 3:
                if (event.f1944d > 0 && (c1976i = c1034e.f3272M) != null) {
                    EnumC1101b.m1809a(c1976i);
                }
                C23125g c23125g = c1034e.f3274b;
                int i10 = event.f1944d;
                if (i10 > 0) {
                    synchronized (c23125g) {
                        c23125g.f77216m += i10;
                        c23125g.f77206c.mo3796c(new C24287b(null, EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE));
                        break;
                    }
                } else {
                    c23125g.m29415d();
                }
                c1034e.m1745d();
                return;
            case 4:
                int i11 = c1034e.f3271L;
                if (i11 > 0) {
                    c1034e.f3276d.m29411b(new C0265a(C0265a.a.SERVER_ERROR_ITEMS, i11));
                    c1034e.f3271L = 0;
                }
                c1034e.f3274b.m29415d();
                return;
            case 5:
                c1034e.m1745d();
                return;
            case 6:
                for (C1909b c1909b : event.f1942b) {
                    synchronized (c1034e.f3284x) {
                        try {
                            InterfaceC0136b interfaceC0136b = (InterfaceC0136b) c1034e.f3284x.remove(Long.valueOf(c1909b.f6232a));
                            if (interfaceC0136b != null) {
                                interfaceC0136b.mo318e();
                            }
                            if (interfaceC0136b != null) {
                                interfaceC0136b.dispose();
                            }
                            Unit unit = Unit.f64582a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C24390b c24390b = new C24390b(C24391c.a.CANCEL);
                    c24390b.f82407b = c1909b;
                    c1034e.f3282k.mo1744c(c24390b);
                    c1034e.f3274b.m29414c(new C23301b(c1909b));
                }
                C1603x c1603x = c1034e.f3278f;
                Cursor cursorRawQuery = c1603x.getReadableDatabase() != null ? c1603x.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                c1034e.f3274b.m29419h(cursorRawQuery != null ? cursorRawQuery.getCount() : 0);
                return;
            case 7:
                c1034e.f3271L = 0;
                c1034e.f3274b.mo29412a();
                c1034e.m1746e();
                c1034e.f3282k.mo1744c(new C24389a(C24391c.a.CANCELALL));
                return;
            case 8:
                BaseContentItem baseContentItem2 = event.f1943c;
                if (baseContentItem2 != null) {
                    baseContentItem2.getContentType();
                    baseContentItem2.getPersistentId();
                    C23125g c23125g2 = c1034e.f3274b;
                    c23125g2.m29417f(new C23301b(baseContentItem2), EnumC23303d.START);
                    C0569d c0569d = c23125g2.f77204a;
                    C23301b c23301b = new C23301b(baseContentItem2.getId(), baseContentItem2.getPersistentId());
                    c0569d.getClass();
                    synchronized (c0569d) {
                        c0569d.f1923b.remove(c23301b);
                    }
                    return;
                }
                return;
            case 9:
                c1034e.f3274b.f77212i.mo1744c(new C10530b());
                return;
            case 10:
                BaseContentItem baseContentItem3 = event.f1943c;
                if (baseContentItem3 != null) {
                    baseContentItem3.getContentType();
                    baseContentItem3.getPersistentId();
                    C23125g c23125g3 = c1034e.f3274b;
                    C23301b c23301b2 = new C23301b(baseContentItem3);
                    c23301b2.getId();
                    c23125g3.m29417f(c23301b2, EnumC23303d.COMPLETE);
                    c23125g3.f77212i.mo1744c(new C10530b(baseContentItem3));
                    return;
                }
                return;
            case 11:
                if (c1034e.f3270H == null) {
                    C4406g.m6733c().m6737g();
                    C4406g.m6733c().f14984e.m32278i(c1034e.f3280h).mo32274d(c1034e);
                    C4406g.m6733c().m6735e();
                    return;
                }
                return;
            case 12:
                BaseContentItem baseContentItem4 = event.f1943c;
                if (baseContentItem4 != null) {
                    baseContentItem4.getContentType();
                    baseContentItem4.getPersistentId();
                    if (c1034e.f3283l.m10288p()) {
                        c1034e.f3283l.mo1744c(new C0570e(C0568c.a.DOWNLOAD_PAUSED, C1477b.m2534h((BasePlaybackItem) baseContentItem4)));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                BaseContentItem baseContentItem5 = event.f1943c;
                Objects.toString(baseContentItem5);
                if (baseContentItem5 != null) {
                    baseContentItem5.getContentType();
                    baseContentItem5.getId();
                    Objects.toString(Thread.currentThread());
                    return;
                }
                return;
            case 14:
                BaseContentItem baseContentItem6 = event.f1943c;
                if (baseContentItem6 != null) {
                    baseContentItem6.getTitle();
                }
                BaseContentItem baseContentItem7 = event.f1943c;
                if (baseContentItem7 != null) {
                    C0821f c0821f = C0821f.f2777a;
                    C0817b c0817b = new C0817b(baseContentItem7, null);
                    c0821f.getClass();
                    C0821f.m1466b(c0817b);
                    return;
                }
                return;
            case 15:
                return;
            default:
                Objects.toString(event.f1941a);
                return;
        }
    }

    @Override // ee.InterfaceC18280a
    /* JADX INFO: renamed from: b */
    public void mo1741b(Bitmap bitmap) {
        C18732b c18732b = C18297r.f58809v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f10 = width;
            int height = bitmap.getHeight();
            int i10 = (int) (((9.0f * f10) / 16.0f) + 0.5f);
            float f11 = (i10 - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f11, f10, height + f11);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, i10, config);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = bitmapCreateBitmap;
        }
        ((C18297r) this.f3268a).m24314c(bitmap2, 0);
    }

    public C1032c(C18297r c18297r) {
        Objects.requireNonNull(c18297r);
        this.f3268a = c18297r;
    }
}
