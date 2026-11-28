package com.apple.mediaservices.amsuikit.p588ui.components;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import com.apple.android.music.settings2.fragment.C14953a;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import p116F7.C1336s;
import p151H0.C1852h;
import p273N.C3773c;
import p273N.C3777g;
import p298O4.C4345B;
import p377S.C5549O;
import p389Sb.C6046f2;
import p567b9.C9880d;
import p610e0.AbstractC18217b;
import p610e0.C18218c;
import p610e0.C18219d;
import p610e0.C18221f;
import p610e0.C18223h;
import p610e0.InterfaceC18222g;
import p648g0.C18591A;
import p648g0.C18609o;
import p648g0.C18619y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16240e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53691a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53692b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53693c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53694d;

    public /* synthetic */ C16240e(Object obj, Object obj2, Object obj3, int i10) {
        this.f53691a = i10;
        this.f53692b = obj;
        this.f53693c = obj2;
        this.f53694d = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f53691a) {
            case 0:
                return AppleDialogKt.AppleDialog$lambda$10$lambda$9((List) this.f53692b, (InterfaceC21233l) this.f53693c, (DialogRequest) this.f53694d, (DialogAction) obj);
            default:
                C3777g c3777g = (C3777g) obj;
                ?? r10 = ((C18218c) this.f53692b).f58579a;
                int size = ((Collection) r10).size();
                for (int i10 = 0; i10 < size; i10++) {
                    AbstractC18217b abstractC18217b = (AbstractC18217b) r10.get(i10);
                    if (abstractC18217b instanceof C18219d) {
                        C18219d c18219d = (C18219d) abstractC18217b;
                        C3777g.m5764b(c3777g, new C5549O(c18219d, 1), ((C18219d) abstractC18217b).f58581c != 0 ? new C1852h(-1930700965, new C18609o.a(c18219d), true) : null, new C9880d(c18219d, 2, (InterfaceC18222g) this.f53694d), 6);
                    } else if (abstractC18217b instanceof C18223h) {
                        C18223h c18223h = (C18223h) abstractC18217b;
                        Context context = (Context) this.f53693c;
                        if (context != null) {
                            int i11 = c18223h.f58590c;
                            TextClassification textClassification = c18223h.f58589b;
                            if (i11 < 0) {
                                C14953a c14953a = new C14953a(textClassification);
                                Drawable icon = textClassification.getIcon();
                                C3777g.m5764b(c3777g, c14953a, icon != null ? new C1852h(-1123224187, new C18591A(icon), true) : null, new C18619y(context, 0, textClassification), 6);
                            } else {
                                RemoteAction remoteAction = textClassification.getActions().get(i11);
                                C3777g.m5764b(c3777g, new C1336s(remoteAction, 2), ((i11 == 0) || remoteAction.shouldShowIcon()) ? new C1852h(-1261173016, new C6046f2(remoteAction, 1), true) : null, new C4345B(remoteAction, 11), 6);
                            }
                        }
                    } else if (abstractC18217b instanceof C18221f) {
                        c3777g.f12760a.add(C3773c.f12747b);
                    }
                }
                return Unit.f64582a;
        }
    }
}
