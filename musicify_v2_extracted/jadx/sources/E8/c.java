package E8;

import G8.x;
import Kh.n;
import Re.A1;
import Re.C2007y1;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p104ee.r;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Dh.e, p104ee.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3263a;

    public /* synthetic */ c(Object obj) {
        this.f3263a = obj;
    }

    public static c a(String str) {
        return new c((TextUtils.isEmpty(str) || str.length() > 1) ? A1.UNINITIALIZED : C2007y1.e(str.charAt(0)));
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Hh.i iVar;
        C8.h event = (C8.h) obj;
        l.g(event, "event");
        e eVar = (e) this.f3263a;
        eVar.getClass();
        Objects.toString(event.f1945a);
        switch (e.a.f3280a[event.f1945a.ordinal()]) {
            case 1:
                eVar.f3274g.f();
                eVar.f3278x.size();
                eVar.e();
                eVar.f3269b.h(event.f1948d);
                if (event.f1948d > 0) {
                    eVar.d();
                    return;
                }
                n nVarH = p522zh.i.h(eVar.f3269b);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                Oh.b bVar = Wh.a.f25061b;
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(bVar, "scheduler is null");
                eVar.f3267M = new Kh.d(nVarH, bVar).j(f.f3283a, Fh.a.f4432e);
                return;
            case 2:
                BaseContentItem baseContentItem = event.f1947c;
                List<H8.b> list = event.f1946b;
                if (list.isEmpty()) {
                    return;
                }
                Hh.i iVar2 = eVar.f3267M;
                if (iVar2 != null) {
                    Eh.b.a(iVar2);
                }
                if (baseContentItem == null) {
                    eVar.f3269b.e(new p398t8.b(list.get(0)), new p398t8.b(list.get(0)));
                    return;
                } else {
                    eVar.f3269b.e(new p398t8.b(baseContentItem), new p398t8.b(list.get(0)));
                    return;
                }
            case 3:
                if (event.f1948d > 0 && (iVar = eVar.f3267M) != null) {
                    Eh.b.a(iVar);
                }
                p379s8.g gVar = eVar.f3269b;
                int i10 = event.f1948d;
                if (i10 > 0) {
                    synchronized (gVar) {
                        gVar.f75484m += i10;
                        gVar.f75475c.c(new p448w2.b(null, p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE));
                        break;
                    }
                } else {
                    gVar.d();
                }
                eVar.d();
                return;
            case 4:
                int i11 = eVar.f3266L;
                if (i11 > 0) {
                    eVar.f3271d.b(new B8.a(B8.a.EnumC0014a.SERVER_ERROR_ITEMS, i11));
                    eVar.f3266L = 0;
                }
                eVar.f3269b.d();
                return;
            case 5:
                eVar.d();
                return;
            case 6:
                for (H8.b bVar2 : event.f1946b) {
                    synchronized (eVar.f3278x) {
                        try {
                            Ah.b bVar3 = (Ah.b) eVar.f3278x.remove(Long.valueOf(bVar2.f6179a));
                            if (bVar3 != null) {
                                bVar3.e();
                            }
                            if (bVar3 != null) {
                                bVar3.dispose();
                            }
                            Unit unit = Unit.f62964a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    p454w8.b bVar4 = new p454w8.b(w8.c.a.CANCEL);
                    bVar4.f80571b = bVar2;
                    eVar.f3277k.c(bVar4);
                    eVar.f3269b.c(new p398t8.b(bVar2));
                }
                x xVar = eVar.f3273f;
                Cursor cursorRawQuery = xVar.getReadableDatabase() != null ? xVar.getReadableDatabase().rawQuery("SELECT * FROM  downloadable_item ", null) : null;
                eVar.f3269b.h(cursorRawQuery != null ? cursorRawQuery.getCount() : 0);
                return;
            case 7:
                eVar.f3266L = 0;
                eVar.f3269b.a();
                eVar.e();
                eVar.f3277k.c(new p454w8.a(w8.c.a.CANCELALL));
                return;
            case 8:
                BaseContentItem baseContentItem2 = event.f1947c;
                if (baseContentItem2 != null) {
                    baseContentItem2.getContentType();
                    baseContentItem2.getPersistentId();
                    p379s8.g gVar2 = eVar.f3269b;
                    gVar2.f(new p398t8.b(baseContentItem2), p398t8.d.START);
                    C8.d dVar = gVar2.f75473a;
                    p398t8.b bVar5 = new p398t8.b(baseContentItem2.getId(), baseContentItem2.getPersistentId());
                    dVar.getClass();
                    synchronized (dVar) {
                        dVar.f1927b.remove(bVar5);
                    }
                    return;
                }
                return;
            case 9:
                eVar.f3269b.f75481i.c(new com.apple.android.mediaservices.utils.b());
                return;
            case 10:
                BaseContentItem baseContentItem3 = event.f1947c;
                if (baseContentItem3 != null) {
                    baseContentItem3.getContentType();
                    baseContentItem3.getPersistentId();
                    p379s8.g gVar3 = eVar.f3269b;
                    p398t8.b bVar6 = new p398t8.b(baseContentItem3);
                    bVar6.getId();
                    gVar3.f(bVar6, p398t8.d.COMPLETE);
                    gVar3.f75481i.c(new com.apple.android.mediaservices.utils.b(baseContentItem3));
                    return;
                }
                return;
            case 11:
                if (eVar.f3265H == null) {
                    O7.g.c().g();
                    O7.g.c().f14795e.i(eVar.f3275h).d(eVar);
                    O7.g.c().e();
                    return;
                }
                return;
            case 12:
                BaseContentItem baseContentItem4 = event.f1947c;
                if (baseContentItem4 != null) {
                    baseContentItem4.getContentType();
                    baseContentItem4.getPersistentId();
                    if (eVar.l.p()) {
                        eVar.l.c(new C8.e(C8.c.a.DOWNLOAD_PAUSED, G.b.h((BasePlaybackItem) baseContentItem4)));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                BaseContentItem baseContentItem5 = event.f1947c;
                Objects.toString(baseContentItem5);
                if (baseContentItem5 != null) {
                    baseContentItem5.getContentType();
                    baseContentItem5.getId();
                    Objects.toString(Thread.currentThread());
                    return;
                }
                return;
            case 14:
                BaseContentItem baseContentItem6 = event.f1947c;
                if (baseContentItem6 != null) {
                    baseContentItem6.getTitle();
                }
                BaseContentItem baseContentItem7 = event.f1947c;
                if (baseContentItem7 != null) {
                    D8.f fVar = D8.f.f2775a;
                    D8.b bVar7 = new D8.b(baseContentItem7, null);
                    fVar.getClass();
                    D8.f.b(bVar7);
                    return;
                }
                return;
            case 15:
                return;
            default:
                Objects.toString(event.f1945a);
                return;
        }
    }

    @Override // p104ee.a
    public void b(Bitmap bitmap) {
        C4993b c4993b = r.f57290v;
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
        ((r) this.f3263a).c(bitmap2, 0);
    }

    public c(r rVar) {
        Objects.requireNonNull(rVar);
        this.f3263a = rVar;
    }
}
