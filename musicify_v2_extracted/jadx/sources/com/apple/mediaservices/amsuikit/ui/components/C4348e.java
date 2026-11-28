package com.apple.mediaservices.amsuikit.ui.components;

import S.O;
import Sb.C2190f2;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import com.apple.android.music.settings2.fragment.C4070a;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import p033b9.C3090d;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4348e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52280d;

    public /* synthetic */ C4348e(Object obj, Object obj2, Object obj3, int i10) {
        this.f52277a = i10;
        this.f52278b = obj;
        this.f52279c = obj2;
        this.f52280d = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f52277a) {
            case 0:
                return AppleDialogKt.AppleDialog$lambda$10$lambda$9((List) this.f52278b, (p308oi.l) this.f52279c, (DialogRequest) this.f52280d, (DialogAction) obj);
            default:
                N.g gVar = (N.g) obj;
                ?? r10 = ((p090e0.c) this.f52278b).f57066a;
                int size = ((Collection) r10).size();
                for (int i10 = 0; i10 < size; i10++) {
                    p090e0.b bVar = (p090e0.b) r10.get(i10);
                    if (bVar instanceof p090e0.d) {
                        p090e0.d dVar = (p090e0.d) bVar;
                        N.g.b(gVar, new O(dVar, 1), ((p090e0.d) bVar).f57068c != 0 ? new H0.h(-1930700965, new g0.o.a(dVar), true) : null, new C3090d(dVar, 2, (p090e0.g) this.f52280d), 6);
                    } else if (bVar instanceof p090e0.h) {
                        p090e0.h hVar = (p090e0.h) bVar;
                        Context context = (Context) this.f52279c;
                        if (context != null) {
                            int i11 = hVar.f57077c;
                            TextClassification textClassification = hVar.f57076b;
                            if (i11 < 0) {
                                C4070a c4070a = new C4070a(textClassification);
                                Drawable icon = textClassification.getIcon();
                                N.g.b(gVar, c4070a, icon != null ? new H0.h(-1123224187, new p132g0.A(icon), true) : null, new p132g0.y(context, 0, textClassification), 6);
                            } else {
                                RemoteAction remoteAction = textClassification.getActions().get(i11);
                                N.g.b(gVar, new F7.s(remoteAction, 2), ((i11 == 0) || remoteAction.shouldShowIcon()) ? new H0.h(-1261173016, new C2190f2(remoteAction, 1), true) : null, new O4.B(remoteAction, 11), 6);
                            }
                        }
                    } else if (bVar instanceof p090e0.f) {
                        gVar.f12607a.add(N.c.f12594b);
                    }
                }
                return Unit.f62964a;
        }
    }
}
