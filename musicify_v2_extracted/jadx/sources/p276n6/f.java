package p276n6;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p020ai.n;
import p178i6.c;
import p178i6.g;
import p198j6.b;
import p198j6.h;
import p198j6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f65739a = new c(0);

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65740a;

        static {
            int[] iArr = new int[p198j6.c.values().length];
            try {
                iArr[p198j6.c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p198j6.c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p198j6.c.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f65740a = iArr;
        }
    }

    public static final boolean a(g gVar) {
        int i10 = a.f65740a[gVar.f59595f.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new n();
            }
            h hVar = gVar.f59588D.f59575a;
            h hVar2 = gVar.w;
            if (hVar != null || !(hVar2 instanceof b)) {
                p219k6.a aVar = gVar.f59592c;
                if (!(aVar instanceof p219k6.b) || !(hVar2 instanceof k)) {
                    return false;
                }
                p219k6.b bVar = (p219k6.b) aVar;
                if (!(bVar.getView() instanceof ImageView) || bVar.getView() != ((k) hVar2).getView()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final Drawable b(g gVar, ColorDrawable colorDrawable, Integer num) {
        if (colorDrawable == null) {
            colorDrawable = null;
            if (num != null) {
                if (num.intValue() == 0) {
                    return null;
                }
                Context context = gVar.f59590a;
                int iIntValue = num.intValue();
                Drawable drawableF = Bj.a.f(context, iIntValue);
                if (drawableF != null) {
                    return drawableF;
                }
                throw new IllegalStateException(F9.c.a(iIntValue, "Invalid resource ID: ").toString());
            }
        }
        return colorDrawable;
    }
}
