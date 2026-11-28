package T7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;
import p020ai.n;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f21162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21163b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21164a;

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
            f21164a = iArr;
        }
    }

    public c() {
        this(0);
    }

    @Override // p238l6.c
    public final String a() {
        return this.f21163b;
    }

    @Override // p238l6.c
    public final Bitmap b(Bitmap bitmap, g gVar) {
        float f10;
        p198j6.a aVar = gVar.f60225a;
        int width = aVar instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar).f60219a : bitmap.getWidth();
        p198j6.a aVar2 = gVar.f60226b;
        int height = aVar2 instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar2).f60219a : bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        float f11 = width;
        float f12 = height;
        float fMax = Math.max(f11 / bitmap.getWidth(), f12 / bitmap.getHeight());
        float width2 = bitmap.getWidth() * fMax;
        float height2 = fMax * bitmap.getHeight();
        float f13 = 2;
        float f14 = (f11 - width2) / f13;
        int i10 = b.f21164a[this.f21162a.ordinal()];
        if (i10 == 1) {
            f10 = 0.0f;
        } else if (i10 == 2) {
            f10 = (f12 - height2) / f13;
        } else {
            if (i10 != 3) {
                throw new n();
            }
            f10 = f12 - height2;
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (Rect) null, new RectF(f14, f10, width2 + f14, height2 + f10), (Paint) null);
        return bitmapCreateBitmap;
    }

    public c(int i10) {
        a cropType = a.CENTER;
        l.g(cropType, "cropType");
        this.f21162a = cropType;
        this.f21163b = c.class.getName() + "-" + cropType;
    }
}
