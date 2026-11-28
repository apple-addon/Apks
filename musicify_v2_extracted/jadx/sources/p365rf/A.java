package p365rf;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f74949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f74950b;

        public a(b bVar, c cVar) {
            this.f74949a = bVar;
            this.f74950b = cVar;
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            c cVar = new c();
            c cVar2 = this.f74950b;
            cVar.f74951a = cVar2.f74951a;
            cVar.f74952b = cVar2.f74952b;
            cVar.f74953c = cVar2.f74953c;
            cVar.f74954d = cVar2.f74954d;
            return this.f74949a.b(view, v9, cVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        V b(View view, V v9, c cVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74954d;
    }

    public static Rect a(View view, View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, view2.getWidth() + i12, view2.getHeight() + i13);
    }

    public static void b(View view, b bVar) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        c cVar = new c();
        cVar.f74951a = paddingStart;
        cVar.f74952b = paddingTop;
        cVar.f74953c = paddingEnd;
        cVar.f74954d = paddingBottom;
        E.d.m(view, new a(bVar, cVar));
        if (view.isAttachedToWindow()) {
            E.c.b(view);
        } else {
            view.addOnAttachStateChangeListener(new B());
        }
    }

    public static float c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static boolean d(View view) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
