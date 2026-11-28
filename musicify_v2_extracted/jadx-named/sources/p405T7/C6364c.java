package p405T7;

import ai.C8537n;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p746l6.InterfaceC20130c;

/* JADX INFO: renamed from: T7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6364c implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final a f21427a;

    /* JADX INFO: renamed from: b */
    public final String f21428b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: T7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a BOTTOM;
        public static final a CENTER;
        public static final a TOP;

        static {
            a aVar = new a("TOP", 0);
            TOP = aVar;
            a aVar2 = new a("CENTER", 1);
            CENTER = aVar2;
            a aVar3 = new a("BOTTOM", 2);
            BOTTOM = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: T7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21429a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21429a = iArr;
        }
    }

    public C6364c() {
        this(0);
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f21428b;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
        float f10;
        AbstractC19315a abstractC19315a = c19321g.f61796a;
        int width = abstractC19315a instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a).f61790a : bitmap.getWidth();
        AbstractC19315a abstractC19315a2 = c19321g.f61797b;
        int height = abstractC19315a2 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a2).f61790a : bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        float f11 = width;
        float f12 = height;
        float fMax = Math.max(f11 / bitmap.getWidth(), f12 / bitmap.getHeight());
        float width2 = bitmap.getWidth() * fMax;
        float height2 = fMax * bitmap.getHeight();
        float f13 = 2;
        float f14 = (f11 - width2) / f13;
        int i10 = b.f21429a[this.f21427a.ordinal()];
        if (i10 == 1) {
            f10 = 0.0f;
        } else if (i10 == 2) {
            f10 = (f12 - height2) / f13;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            f10 = f12 - height2;
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, new RectF(f14, f10, width2 + f14, height2 + f10), (Paint) null);
        return bitmapCreateBitmap;
    }

    public C6364c(int i10) {
        a cropType = a.CENTER;
        C19981l.m26525g(cropType, "cropType");
        this.f21427a = cropType;
        this.f21428b = C6364c.class.getName() + "-" + cropType;
    }
}
