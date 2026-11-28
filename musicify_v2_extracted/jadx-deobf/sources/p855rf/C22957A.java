package p855rf;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: rf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22957A {

    /* JADX INFO: renamed from: rf.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC24895q {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f76671a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ c f76672b;

        public a(b bVar, c cVar) {
            this.f76671a = bVar;
            this.f76672b = cVar;
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            c cVar = new c();
            c cVar2 = this.f76672b;
            cVar.f76673a = cVar2.f76673a;
            cVar.f76674b = cVar2.f76674b;
            cVar.f76675c = cVar2.f76675c;
            cVar.f76676d = cVar2.f76676d;
            return this.f76671a.mo224b(view, c24877v, cVar);
        }
    }

    /* JADX INFO: renamed from: rf.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: b */
        C24877V mo224b(View view, C24877V c24877v, c cVar);
    }

    /* JADX INFO: renamed from: rf.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f76673a;

        /* JADX INFO: renamed from: b */
        public int f76674b;

        /* JADX INFO: renamed from: c */
        public int f76675c;

        /* JADX INFO: renamed from: d */
        public int f76676d;
    }

    /* JADX INFO: renamed from: a */
    public static Rect m29275a(View view, View view2) {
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

    /* JADX INFO: renamed from: b */
    public static void m29276b(View view, b bVar) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        c cVar = new c();
        cVar.f76673a = paddingStart;
        cVar.f76674b = paddingTop;
        cVar.f76675c = paddingEnd;
        cVar.f76676d = paddingBottom;
        C24861E.d.m30944m(view, new a(bVar, cVar));
        if (view.isAttachedToWindow()) {
            C24861E.c.m30931b(view);
        } else {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC22958B());
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m29277c(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m29278d(View view) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        return view.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: e */
    public static PorterDuff.Mode m29279e(int i10, PorterDuff.Mode mode) {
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
