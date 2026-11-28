package p174I3;

import android.animation.ValueAnimator;
import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p195J3.InterfaceC2489b;
import p807p0.C21297B;
import p807p0.C21300D;
import p807p0.C21304H;
import p807p0.C21329d0;
import p807p0.EnumC21348n;
import p807p0.InterfaceC21301E;
import p855rf.C22970j;

/* JADX INFO: renamed from: I3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2212d implements C0549w.a, AbstractC10469w.b, InterfaceC0873e, InterfaceC21301E, C22970j.a {
    /* JADX INFO: renamed from: d */
    public static String m3577d(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* JADX INFO: renamed from: e */
    public static String m3578e(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m3579f(StringBuilder sb2, int i10, String str, int i11, String str2) {
        sb2.append(i10);
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
    }

    @Override // p855rf.C22970j.a
    /* JADX INFO: renamed from: a */
    public void mo866a(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        PushNotificationsService.lambda$onMessageReceived$0((SVMediaError) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$6$lambda$5(i10, i11, i12);
    }

    @Override // p807p0.InterfaceC21301E
    /* JADX INFO: renamed from: c */
    public C21300D mo3580c(C21329d0 c21329d0) {
        C21300D.a aVarM28060b;
        C21300D.a aVar;
        C21300D c21300d = c21329d0.f69268b;
        if (c21300d == null) {
            return C21304H.m28059a(c21329d0, InterfaceC21301E.a.b.f69189a);
        }
        C21297B c21297b = c21329d0.f69269c;
        boolean z10 = c21329d0.f69267a;
        C21300D.a aVar2 = c21300d.f69178b;
        C21300D.a aVar3 = c21300d.f69177a;
        if (z10) {
            aVarM28060b = C21304H.m28060b(c21329d0, c21297b, aVar3);
            aVar = aVar2;
            aVar2 = aVar3;
            aVar3 = aVarM28060b;
        } else {
            aVarM28060b = C21304H.m28060b(c21329d0, c21297b, aVar2);
            aVar = aVarM28060b;
        }
        if (C19981l.m26521c(aVarM28060b, aVar2)) {
            return c21300d;
        }
        return C21304H.m28063e(new C21300D(aVar3, aVar, c21329d0.m28084a() == EnumC21348n.CROSSED || (c21329d0.m28084a() == EnumC21348n.COLLAPSED && aVar3.f69181b > aVar.f69181b)), c21329d0);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
