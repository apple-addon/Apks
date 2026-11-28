package I3;

import C3.C1004w;
import J3.InterfaceC1328b;
import android.animation.ValueAnimator;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import p311p0.EnumC5631n;

/* JADX INFO: renamed from: I3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1283d implements C1004w.a, AbstractC3245w.b, Dh.e, p311p0.E, rf.j.a {
    public static String d(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String e(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static void f(StringBuilder sb2, int i10, String str, int i11, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
    }

    @Override // rf.j.a
    public void a(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        PushNotificationsService.lambda$onMessageReceived$0((SVMediaError) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$6$lambda$5(i10, i11, i12);
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 d0Var) {
        p0.D.a aVarB;
        p0.D.a aVar;
        p311p0.D d10 = d0Var.f67588b;
        if (d10 == null) {
            return p311p0.H.a(d0Var, p0.E.a.b.f67509a);
        }
        p311p0.B b10 = d0Var.f67589c;
        boolean z10 = d0Var.f67587a;
        p0.D.a aVar2 = d10.f67498b;
        p0.D.a aVar3 = d10.f67497a;
        if (z10) {
            aVarB = p311p0.H.b(d0Var, b10, aVar3);
            aVar = aVar2;
            aVar2 = aVar3;
            aVar3 = aVarB;
        } else {
            aVarB = p311p0.H.b(d0Var, b10, aVar2);
            aVar = aVarB;
        }
        if (kotlin.jvm.internal.l.c(aVarB, aVar2)) {
            return d10;
        }
        return p311p0.H.e(new p311p0.D(aVar3, aVar, d0Var.a() == EnumC5631n.CROSSED || (d0Var.a() == EnumC5631n.COLLAPSED && aVar3.f67501b > aVar.f67501b)), d0Var);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
