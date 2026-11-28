package com.apple.mediaservices.amsuikit.p588ui.components;

import ai.C8537n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.dialoghandling.DialogTextField;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.pageview.C15997a;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.C16201w;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p234L0.C3411d;
import p279N5.C3869Y;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p346Qa.C4775a;
import p346Qa.C4776b;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5577b1;
import p379S1.C5684H;
import p449Vb.C7085A;
import p558b0.C9638T0;
import p723k0.C19635e;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21436c1;
import p920w0.C23926I5;
import p920w0.C23941L;
import p920w0.C23995S5;
import p920w0.C24007U3;
import p920w0.C24149n;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u000f\u001aC\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m26487d2 = {"", MimeTypes.BASE_TYPE_TEXT, "Lkotlin/Function0;", "", "onDismiss", "LO0/i;", "modifier", "AppleDialog", "(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "onComplete", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V", "LS1/H;", "properties", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "dialogAction", "onClick", "DialogActionButton", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V", "AppleDialogPreview", "(Lz0/n;I)V", "AppleDialogPreviewTextFields", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleDialogKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162182 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21222a<Unit> $onDismiss;

        public C162182(InterfaceC21222a<Unit> interfaceC21222a) {
            this.$onDismiss = interfaceC21222a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
            interfaceC21222a.invoke();
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31809O = interfaceC25604n.mo31809O(this.$onDismiss);
            final InterfaceC21222a<Unit> interfaceC21222a = this.$onDismiss;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.h
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return AppleDialogKt.C162182.invoke$lambda$1$lambda$0(interfaceC21222a);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30294c((InterfaceC21222a) objMo31795A, null, false, null, null, null, ComposableSingletons$AppleDialogKt.INSTANCE.m32725getLambda$238106383$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$8 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162208 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21233l<DialogAction, Unit> $doComplete;
        final /* synthetic */ List<DialogAction> $normalButtons;

        /* JADX WARN: Multi-variable type inference failed */
        public C162208(List<DialogAction> list, InterfaceC21233l<? super DialogAction, Unit> interfaceC21233l) {
            this.$normalButtons = list;
            this.$doComplete = interfaceC21233l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, DialogAction dialogAction) {
            interfaceC21233l.invoke(dialogAction);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            for (final DialogAction dialogAction : this.$normalButtons) {
                interfaceC25604n.mo31810P(-1633490746);
                boolean zMo31809O = interfaceC25604n.mo31809O(this.$doComplete) | interfaceC25604n.mo31797C(dialogAction);
                final InterfaceC21233l<DialogAction, Unit> interfaceC21233l = this.$doComplete;
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.i
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return AppleDialogKt.C162208.invoke$lambda$1$lambda$0(interfaceC21233l, dialogAction);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                AppleDialogKt.DialogActionButton(dialogAction, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$9 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162219 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ List<DialogAction> $cancelButtons;
        final /* synthetic */ InterfaceC21233l<DialogAction, Unit> $doComplete;

        /* JADX WARN: Multi-variable type inference failed */
        public C162219(List<DialogAction> list, InterfaceC21233l<? super DialogAction, Unit> interfaceC21233l) {
            this.$cancelButtons = list;
            this.$doComplete = interfaceC21233l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC21233l interfaceC21233l, DialogAction dialogAction) {
            interfaceC21233l.invoke(dialogAction);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            for (final DialogAction dialogAction : this.$cancelButtons) {
                interfaceC25604n.mo31810P(-1633490746);
                boolean zMo31809O = interfaceC25604n.mo31809O(this.$doComplete) | interfaceC25604n.mo31797C(dialogAction);
                final InterfaceC21233l<DialogAction, Unit> interfaceC21233l = this.$doComplete;
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return AppleDialogKt.C162219.invoke$lambda$1$lambda$0(interfaceC21233l, dialogAction);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                AppleDialogKt.DialogActionButton(dialogAction, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreview$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162221 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ DialogRequest $dialogRequest;

        public C162221(DialogRequest dialogRequest) {
            this.$dialogRequest = dialogRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Expected it) {
            C19981l.m26525g(it, "it");
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            DialogRequest dialogRequest = this.$dialogRequest;
            interfaceC25604n.mo31810P(1849434622);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C16246k();
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            AppleDialogKt.AppleDialog(dialogRequest, (InterfaceC21233l<? super Expected<DialogResult>, Unit>) objMo31795A, (InterfaceC4280i) null, interfaceC25604n, 48, 4);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreviewTextFields$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C162231 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ DialogRequest $dialogRequest;
        final /* synthetic */ InterfaceC25623t0<String> $resultDisplay;
        final /* synthetic */ InterfaceC25623t0<Boolean> $showDialog;

        public C162231(InterfaceC25623t0<Boolean> interfaceC25623t0, DialogRequest dialogRequest, InterfaceC25623t0<String> interfaceC25623t1) {
            this.$showDialog = interfaceC25623t0;
            this.$dialogRequest = dialogRequest;
            this.$resultDisplay = interfaceC25623t1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Expected result) {
            List<String> textFields;
            DialogAction selectedAction;
            C19981l.m26525g(result, "result");
            DialogResult dialogResult = (DialogResult) result.getOrNull();
            String strM14454j0 = null;
            String title = (dialogResult == null || (selectedAction = dialogResult.getSelectedAction()) == null) ? null : selectedAction.getTitle();
            if (dialogResult != null && (textFields = dialogResult.getTextFields()) != null) {
                strM14454j0 = C10083v.m14454j0(textFields, "\n", null, null, new C16247l(), 30);
            }
            interfaceC25623t0.setValue("button=" + title + "\nfields:\n" + strM14454j0);
            interfaceC25623t1.setValue(Boolean.FALSE);
            return Unit.f64582a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invoke$lambda$5$lambda$2$lambda$1$lambda$0(String it) {
            C19981l.m26525g(it, "it");
            return "\"" + it + '\"';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(InterfaceC25623t0 interfaceC25623t0) {
            interfaceC25623t0.setValue(Boolean.TRUE);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.$showDialog;
            DialogRequest dialogRequest = this.$dialogRequest;
            final InterfaceC25623t0<String> interfaceC25623t1 = this.$resultDisplay;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar2);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
            Object obj = InterfaceC25604n.a.f87992a;
            if (zBooleanValue) {
                interfaceC25604n.mo31810P(-1656795802);
                interfaceC25604n.mo31810P(-1633490746);
                boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t1) | interfaceC25604n.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == obj) {
                    objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.ui.components.m
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            return AppleDialogKt.C162231.invoke$lambda$5$lambda$2$lambda$1(interfaceC25623t1, interfaceC25623t0, (Expected) obj2);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                AppleDialogKt.AppleDialog(dialogRequest, (InterfaceC21233l<? super Expected<DialogResult>, Unit>) objMo31795A, (InterfaceC4280i) null, interfaceC25604n, 0, 4);
                interfaceC25604n.mo31804J();
            } else {
                interfaceC25604n.mo31810P(-1656291184);
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31809O2 = interfaceC25604n.mo31809O(interfaceC25623t0);
                Object objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31809O2 || objMo31795A2 == obj) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.ui.components.n
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return AppleDialogKt.C162231.invoke$lambda$5$lambda$4$lambda$3(interfaceC25623t0);
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A2);
                }
                interfaceC25604n.mo31804J();
                C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$99587204$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
                interfaceC25604n.mo31804J();
            }
            C23995S5.m30325b(interfaceC25623t1.getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
            interfaceC25604n.mo31831u();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void AppleDialog(final String text, InterfaceC21222a<Unit> onDismiss, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        boolean z10;
        Object objMo31795A;
        C25613q c25613q;
        InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1932733866);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                if (i13 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C16238c(0, onDismiss);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C24149n.m30406a((InterfaceC21222a) objMo31795A, C1853i.m3073c(1036059406, true, new C162182(onDismiss), c25613qMo31819i), interfaceC4280i2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), C1853i.m3073c(-66702487, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i14) {
                        if ((i14 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        String str = text;
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        C23995S5.m30325b(str, null, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubheadEmph(), interfaceC25604n2, 0, 0, 131066);
                    }
                }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, null, c25613q, (i12 & 896) | 1772592, 0, 16272);
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
            }
            interfaceC4280i3 = interfaceC4280i2;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C15997a(text, onDismiss, interfaceC4280i3, i10, i11, 1);
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z10) {
                objMo31795A = new C16238c(0, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16238c(0, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A, C1853i.m3073c(1036059406, true, new C162182(onDismiss), c25613qMo31819i), interfaceC4280i2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), C1853i.m3073c(-66702487, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String str = text;
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(str, null, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubheadEmph(), interfaceC25604n2, 0, 0, 131066);
                }
            }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, null, c25613q, (i12 & 896) | 1772592, 0, 16272);
        } else {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z10) {
                objMo31795A = new C16238c(0, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16238c(0, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A, C1853i.m3073c(1036059406, true, new C162182(onDismiss), c25613qMo31819i), interfaceC4280i2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), C1853i.m3073c(-66702487, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String str = text;
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(str, null, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubheadEmph(), interfaceC25604n2, 0, 0, 131066);
                }
            }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, null, c25613q, (i12 & 896) | 1772592, 0, 16272);
        }
        interfaceC4280i3 = interfaceC4280i2;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15997a(text, onDismiss, interfaceC4280i3, i10, i11, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$10$lambda$9(List list, InterfaceC21233l interfaceC21233l, DialogRequest dialogRequest, DialogAction button) {
        C19981l.m26525g(button, "button");
        List list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C19635e) ((Pair) it.next()).getFirst()).m26202b().f63340c.toString());
        }
        interfaceC21233l.invoke(DialogResult.INSTANCE.make(dialogRequest, button.getIdentifier(), arrayList));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$12$lambda$11(InterfaceC21233l interfaceC21233l) {
        interfaceC21233l.invoke(Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "user cancelled dialog", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null)));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$13(DialogRequest dialogRequest, InterfaceC21233l interfaceC21233l, C5684H c5684h, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AppleDialog(dialogRequest, interfaceC21233l, c5684h, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$2(String str, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AppleDialog(str, (InterfaceC21222a<Unit>) interfaceC21222a, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$3(DialogRequest dialogRequest, InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AppleDialog(dialogRequest, (InterfaceC21233l<? super Expected<DialogResult>, Unit>) interfaceC21233l, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void AppleDialogPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1179716792);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSKit.INSTANCE.init();
            DialogRequest dialogRequest = new DialogRequest("title", "message", null, null, 8, null);
            dialogRequest.setActions(C10076o.m14390t(new DialogAction("ok", ""), new DialogAction("cancel", DialogAction.Style.Cancel, "")));
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(2088467828, true, new C162221(dialogRequest), c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return AppleDialogKt.AppleDialogPreview$lambda$18(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialogPreview$lambda$18(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        AppleDialogPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void AppleDialogPreviewTextFields(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1208969966);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSKit.INSTANCE.init();
            DialogTextField dialogTextField = new DialogTextField(DialogTextField.KeyboardType.Email, false, "email", null, 1L);
            DialogTextField.KeyboardType keyboardType = DialogTextField.KeyboardType.Alphanumeric;
            DialogRequest dialogRequest = new DialogRequest("title", "message", null, C10076o.m14390t(dialogTextField, new DialogTextField(keyboardType, false, "alphanumeric", null, 2L), new DialogTextField(DialogTextField.KeyboardType.Numeric, false, "numeric", null, 3L), new DialogTextField(keyboardType, false, "prefilled value", "prefilled", 4L), new DialogTextField(keyboardType, true, "secure", null, 5L)));
            dialogRequest.setActions(C10076o.m14390t(new DialogAction("ok", ""), new DialogAction("cancel", DialogAction.Style.Cancel, "")));
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C4775a(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            Object[] objArr2 = new Object[0];
            c25613qMo31819i.mo31810P(1849434622);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C4776b(5);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, C1853i.m3073c(667044558, true, new C162231((InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 48), dialogRequest, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16201w(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 AppleDialogPreviewTextFields$lambda$20$lambda$19() {
        return C0558f.m1093h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 AppleDialogPreviewTextFields$lambda$22$lambda$21() {
        return C0558f.m1093h(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialogPreviewTextFields$lambda$23(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        AppleDialogPreviewTextFields(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DialogActionButton(final DialogAction dialogAction, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1919934216);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(dialogAction) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (dialogAction == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C16236a(i10, 0, dialogAction, interfaceC21222a);
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C7085A(1, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23941L.m30294c((InterfaceC21222a) objMo31795A, C21436c1.m28181a(InterfaceC4280i.a.f14547a, "apple-dialog-button"), false, null, null, null, C1853i.m3073c(-1955933259, true, new InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.DialogActionButton.3
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5577b1, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5577b1 TextButton, InterfaceC25604n interfaceC25604n2, int i12) {
                    C19981l.m26525g(TextButton, "$this$TextButton");
                    if ((i12 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String title = dialogAction.getTitle();
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(title, null, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).m32763getTintColor0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubheadEmph(), interfaceC25604n2, 0, 0, 131066);
                }
            }, c25613qMo31819i), c25613qMo31819i, 805306416, 508);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C16239d(dialogAction, interfaceC21222a, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$14(DialogAction dialogAction, InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        DialogActionButton(dialogAction, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$16$lambda$15(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$17(DialogAction dialogAction, InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        DialogActionButton(dialogAction, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void AppleDialog(DialogRequest dialogRequest, InterfaceC21233l<? super Expected<DialogResult>, Unit> onComplete, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final DialogRequest dialogRequest2;
        final InterfaceC21233l<? super Expected<DialogResult>, Unit> interfaceC21233l;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(dialogRequest, "dialogRequest");
        C19981l.m26525g(onComplete, "onComplete");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(599419271);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(dialogRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onComplete) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            interfaceC21233l = onComplete;
            dialogRequest2 = dialogRequest;
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i3 = interfaceC4280i;
            boolean z10 = false;
            AppleDialog(dialogRequest, onComplete, new C5684H(7, z10, z10), interfaceC4280i3, c25613qMo31819i, (i12 & 14) | C13449BR.showDescription | (i12 & 112) | ((i12 << 3) & 7168), 0);
            dialogRequest2 = dialogRequest;
            interfaceC21233l = onComplete;
            interfaceC4280i2 = interfaceC4280i3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    DialogRequest dialogRequest3 = dialogRequest2;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    int i14 = i10;
                    int i15 = i11;
                    return AppleDialogKt.AppleDialog$lambda$3(dialogRequest3, interfaceC21233l2, interfaceC4280i2, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0108 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0160  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d  */
    /* JADX WARN: Code duplicated, block: B:86:0x018f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0196 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0198  */
    /* JADX WARN: Code duplicated, block: B:94:0x020a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0135 A[SYNTHETIC] */
    public static final void AppleDialog(final DialogRequest dialogRequest, final InterfaceC21233l<? super Expected<DialogResult>, Unit> onComplete, final C5684H properties, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        InterfaceC4280i interfaceC4280i3;
        boolean zMo31809O;
        Object objMo31795A;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean zMo31809O2;
        ArrayList arrayList3;
        String initialText;
        Object obj;
        final List list;
        int i13;
        boolean z10;
        boolean zMo31797C;
        Object objMo31795A2;
        boolean z11;
        Object objMo31795A3;
        final InterfaceC4280i interfaceC4280i4;
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(dialogRequest, "dialogRequest");
        C19981l.m26525g(onComplete, "onComplete");
        C19981l.m26525g(properties, "properties");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1389993984);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(dialogRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onComplete) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(properties) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) != 1170 && c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                interfaceC4280i4 = interfaceC4280i2;
            } else {
                if (i14 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                c25613qMo31819i.mo31810P(5004770);
                zMo31809O = c25613qMo31819i.mo31809O(dialogRequest);
                objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (!zMo31809O || objMo31795A == c26305a) {
                    List<DialogAction> actions = dialogRequest.getActions();
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (Object obj2 : actions) {
                        if (((DialogAction) obj2).getStyle() == DialogAction.Style.Normal) {
                            arrayList.add(obj2);
                        } else {
                            arrayList2.add(obj2);
                        }
                    }
                    Pair pair = new Pair(arrayList, arrayList2);
                    c25613qMo31819i.mo31830t(pair);
                    objMo31795A = pair;
                }
                Pair pair2 = (Pair) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                List list2 = (List) pair2.component1();
                List list3 = (List) pair2.component2();
                c25613qMo31819i.mo31810P(5004770);
                zMo31809O2 = c25613qMo31819i.mo31809O(dialogRequest);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                obj = objMo31795A4;
                if (!zMo31809O2 || objMo31795A4 == c26305a) {
                    List<DialogTextField> textFields = dialogRequest.getTextFields();
                    arrayList3 = new ArrayList(C10077p.m14397A(textFields, 10));
                    for (DialogTextField dialogTextField : textFields) {
                        initialText = dialogTextField.getInitialText();
                        if (initialText == null) {
                            initialText = "";
                        }
                        arrayList3.add(new Pair(new C19635e(initialText), dialogTextField));
                    }
                    c25613qMo31819i.mo31830t(arrayList3);
                    obj = arrayList3;
                }
                list = (List) obj;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1746271574);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(list);
                i13 = i12 & 112;
                if (i13 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zMo31797C = zMo31797C2 | z10 | c25613qMo31819i.mo31797C(dialogRequest);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C16240e(list, onComplete, dialogRequest, 0);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(interfaceC4280i3, "apple-dialog");
                c25613qMo31819i.mo31810P(5004770);
                if (i13 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (!z11 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C3869Y(onComplete, 4);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C25613q c25613q2 = c25613qMo31819i;
                C24149n.m30406a((InterfaceC21222a) objMo31795A3, C1853i.m3073c(2029332664, true, new C162208(list2, interfaceC21233l), c25613qMo31819i), interfaceC4280iM28181a, C1853i.m3073c(1243334774, true, new C162219(list3, interfaceC21233l), c25613qMo31819i), C1853i.m3073c(457336884, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                            interfaceC25604n2.mo31803I();
                            return;
                        }
                        String title = dialogRequest.getTitle();
                        InterfaceC4280i interfaceC4280iM28181a2 = C21436c1.m28181a(InterfaceC4280i.a.f14547a, "apple-dialog-title");
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        C23995S5.m30325b(title, interfaceC4280iM28181a2, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubhead(), interfaceC25604n2, 48, 0, 131064);
                    }
                }, c25613qMo31819i), C1853i.m3073c(64337939, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[DialogTextField.KeyboardType.values().length];
                            try {
                                iArr[DialogTextField.KeyboardType.Alphanumeric.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[DialogTextField.KeyboardType.Email.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[DialogTextField.KeyboardType.Numeric.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p803oi.InterfaceC21237p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                        invoke(interfaceC25604n2, num.intValue());
                        return Unit.f64582a;
                    }

                    public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                        List<Pair<C19635e, DialogTextField>> list4;
                        int i16;
                        char c10;
                        InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                        if ((i15 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                            interfaceC25604n3.mo31803I();
                            return;
                        }
                        DialogRequest dialogRequest2 = dialogRequest;
                        List<Pair<C19635e, DialogTextField>> list5 = list;
                        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
                        int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n3);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                        if (interfaceC25604n3.mo31821k() == null) {
                            C4060K.m6155g();
                            throw null;
                        }
                        interfaceC25604n3.mo31801G();
                        if (interfaceC25604n3.mo31817g()) {
                            interfaceC25604n3.mo31802H(aVar2);
                        } else {
                            interfaceC25604n3.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                        C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                        String message = dialogRequest2.getMessage();
                        interfaceC25604n3.mo31810P(-619804453);
                        if (message == null) {
                            list4 = list5;
                            i16 = 6;
                        } else {
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            list4 = list5;
                            i16 = 6;
                            C23995S5.m30325b(message, null, aMSUIKitTheme.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n3, 6).getSubhead(), interfaceC25604n2, 0, 0, 131066);
                            interfaceC25604n3 = interfaceC25604n2;
                        }
                        interfaceC25604n3.mo31804J();
                        interfaceC25604n3.mo31810P(-619794391);
                        for (Pair<C19635e, DialogTextField> pair3 : list4) {
                            C19635e c19635eComponent1 = pair3.component1();
                            final DialogTextField dialogTextFieldComponent2 = pair3.component2();
                            int i17 = 1;
                            C1852h c1852hM3073c = C1853i.m3073c(-677316230, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                                @Override // p803oi.InterfaceC21237p
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n4, Integer num) {
                                    invoke(interfaceC25604n4, num.intValue());
                                    return Unit.f64582a;
                                }

                                public final void invoke(InterfaceC25604n interfaceC25604n4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC25604n4.mo31820j()) {
                                        interfaceC25604n4.mo31803I();
                                        return;
                                    }
                                    String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                    if (placeholder == null) {
                                        return;
                                    }
                                    AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                    C23995S5.m30325b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC25604n4, 6).getAppleColorScheme().m32806getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC25604n4, 6).getSubhead(), interfaceC25604n4, 0, 0, 131066);
                                }
                            }, interfaceC25604n3);
                            int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                            if (i18 == 1) {
                                c10 = 3;
                            } else if (i18 != 2) {
                                c10 = 3;
                                if (i18 != 3) {
                                    throw new C8537n();
                                }
                                i17 = 3;
                            } else {
                                c10 = 3;
                                i17 = i16;
                            }
                            int i19 = 0;
                            C9638T0 c9638t0 = new C9638T0(i19, i17, i19, C13449BR.elapsedTimeFormatted);
                            if (dialogTextFieldComponent2.getIsSecure()) {
                                interfaceC25604n3.mo31810P(-2032700238);
                                C24007U3.m30347a(c19635eComponent1, null, false, null, null, c1852hM3073c, 0, (char) 0, c9638t0, null, null, null, interfaceC25604n3, 1572864);
                                interfaceC25604n3.mo31804J();
                            } else {
                                interfaceC25604n3.mo31810P(-2032453416);
                                C23926I5.m30290b(c19635eComponent1, null, false, null, null, c1852hM3073c, c9638t0, null, null, null, null, null, interfaceC25604n3, 12582912);
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n3 = interfaceC25604n2;
                            }
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31831u();
                    }
                }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, properties, c25613q2, 1772592, (i12 << 3) & 7168, 8080);
                interfaceC4280i4 = interfaceC4280i3;
                c25613q = c25613q2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.f
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj3, Object obj4) {
                        int iIntValue = ((Integer) obj4).intValue();
                        DialogRequest dialogRequest2 = dialogRequest;
                        InterfaceC21233l interfaceC21233l2 = onComplete;
                        C5684H c5684h = properties;
                        int i15 = i10;
                        int i16 = i11;
                        return AppleDialogKt.AppleDialog$lambda$13(dialogRequest2, interfaceC21233l2, c5684h, interfaceC4280i4, i15, i16, (InterfaceC25604n) obj3, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        interfaceC4280i2 = interfaceC4280i;
        if ((i12 & 1171) != 1170) {
            if (i14 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25613qMo31819i.mo31810P(5004770);
            zMo31809O = c25613qMo31819i.mo31809O(dialogRequest);
            objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (!zMo31809O) {
                List<DialogAction> actions2 = dialogRequest.getActions();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DialogAction) obj2).getStyle() == DialogAction.Style.Normal) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair3 = new Pair(arrayList, arrayList2);
                c25613qMo31819i.mo31830t(pair3);
                objMo31795A = pair3;
            } else {
                List<DialogAction> actions3 = dialogRequest.getActions();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DialogAction) obj2).getStyle() == DialogAction.Style.Normal) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair4 = new Pair(arrayList, arrayList2);
                c25613qMo31819i.mo31830t(pair4);
                objMo31795A = pair4;
            }
            Pair pair5 = (Pair) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            List list4 = (List) pair5.component1();
            List list5 = (List) pair5.component2();
            c25613qMo31819i.mo31810P(5004770);
            zMo31809O2 = c25613qMo31819i.mo31809O(dialogRequest);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            obj = objMo31795A5;
            if (!zMo31809O2) {
                List<DialogTextField> textFields2 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(C10077p.m14397A(textFields2, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new C19635e(initialText), dialogTextField));
                }
                c25613qMo31819i.mo31830t(arrayList3);
                obj = arrayList3;
            } else {
                List<DialogTextField> textFields3 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(C10077p.m14397A(textFields3, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new C19635e(initialText), dialogTextField));
                }
                c25613qMo31819i.mo31830t(arrayList3);
                obj = arrayList3;
            }
            list = (List) obj;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1746271574);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(list);
            i13 = i12 & 112;
            if (i13 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zMo31797C = zMo31797C3 | z10 | c25613qMo31819i.mo31797C(dialogRequest);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (!zMo31797C) {
                objMo31795A2 = new C16240e(list, onComplete, dialogRequest, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16240e(list, onComplete, dialogRequest, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM28181a2 = C21436c1.m28181a(interfaceC4280i3, "apple-dialog");
            c25613qMo31819i.mo31810P(5004770);
            if (i13 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (!z11) {
                objMo31795A3 = new C3869Y(onComplete, 4);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C3869Y(onComplete, 4);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25613q c25613q3 = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A3, C1853i.m3073c(2029332664, true, new C162208(list4, interfaceC21233l2), c25613qMo31819i), interfaceC4280iM28181a2, C1853i.m3073c(1243334774, true, new C162219(list5, interfaceC21233l2), c25613qMo31819i), C1853i.m3073c(457336884, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String title = dialogRequest.getTitle();
                    InterfaceC4280i interfaceC4280iM28181a3 = C21436c1.m28181a(InterfaceC4280i.a.f14547a, "apple-dialog-title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(title, interfaceC4280iM28181a3, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubhead(), interfaceC25604n2, 48, 0, 131064);
                }
            }, c25613qMo31819i), C1853i.m3073c(64337939, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[DialogTextField.KeyboardType.values().length];
                        try {
                            iArr[DialogTextField.KeyboardType.Alphanumeric.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DialogTextField.KeyboardType.Email.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[DialogTextField.KeyboardType.Numeric.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                    List<Pair<C19635e, DialogTextField>> list6;
                    int i16;
                    char c10;
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                    if ((i15 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                        interfaceC25604n3.mo31803I();
                        return;
                    }
                    DialogRequest dialogRequest2 = dialogRequest;
                    List<Pair<C19635e, DialogTextField>> list7 = list;
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
                    int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n3);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n3.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n3.mo31801G();
                    if (interfaceC25604n3.mo31817g()) {
                        interfaceC25604n3.mo31802H(aVar2);
                    } else {
                        interfaceC25604n3.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                    C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                    String message = dialogRequest2.getMessage();
                    interfaceC25604n3.mo31810P(-619804453);
                    if (message == null) {
                        list6 = list7;
                        i16 = 6;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        list6 = list7;
                        i16 = 6;
                        C23995S5.m30325b(message, null, aMSUIKitTheme.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n3, 6).getSubhead(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n3 = interfaceC25604n2;
                    }
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31810P(-619794391);
                    for (Pair<C19635e, DialogTextField> pair6 : list6) {
                        C19635e c19635eComponent1 = pair6.component1();
                        final DialogTextField dialogTextFieldComponent2 = pair6.component2();
                        int i17 = 1;
                        C1852h c1852hM3073c = C1853i.m3073c(-677316230, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                            @Override // p803oi.InterfaceC21237p
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n4, Integer num) {
                                invoke(interfaceC25604n4, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC25604n interfaceC25604n4, int i18) {
                                if ((i18 & 3) == 2 && interfaceC25604n4.mo31820j()) {
                                    interfaceC25604n4.mo31803I();
                                    return;
                                }
                                String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                if (placeholder == null) {
                                    return;
                                }
                                AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                C23995S5.m30325b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC25604n4, 6).getAppleColorScheme().m32806getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC25604n4, 6).getSubhead(), interfaceC25604n4, 0, 0, 131066);
                            }
                        }, interfaceC25604n3);
                        int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                        if (i18 == 1) {
                            c10 = 3;
                        } else if (i18 != 2) {
                            c10 = 3;
                            if (i18 != 3) {
                                throw new C8537n();
                            }
                            i17 = 3;
                        } else {
                            c10 = 3;
                            i17 = i16;
                        }
                        int i19 = 0;
                        C9638T0 c9638t0 = new C9638T0(i19, i17, i19, C13449BR.elapsedTimeFormatted);
                        if (dialogTextFieldComponent2.getIsSecure()) {
                            interfaceC25604n3.mo31810P(-2032700238);
                            C24007U3.m30347a(c19635eComponent1, null, false, null, null, c1852hM3073c, 0, (char) 0, c9638t0, null, null, null, interfaceC25604n3, 1572864);
                            interfaceC25604n3.mo31804J();
                        } else {
                            interfaceC25604n3.mo31810P(-2032453416);
                            C23926I5.m30290b(c19635eComponent1, null, false, null, null, c1852hM3073c, c9638t0, null, null, null, null, null, interfaceC25604n3, 12582912);
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n3 = interfaceC25604n2;
                        }
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, properties, c25613q3, 1772592, (i12 << 3) & 7168, 8080);
            interfaceC4280i4 = interfaceC4280i3;
            c25613q = c25613q3;
        } else {
            if (i14 != 0) {
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25613qMo31819i.mo31810P(5004770);
            zMo31809O = c25613qMo31819i.mo31809O(dialogRequest);
            objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            if (!zMo31809O) {
                List<DialogAction> actions4 = dialogRequest.getActions();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DialogAction) obj2).getStyle() == DialogAction.Style.Normal) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair6 = new Pair(arrayList, arrayList2);
                c25613qMo31819i.mo31830t(pair6);
                objMo31795A = pair6;
            } else {
                List<DialogAction> actions5 = dialogRequest.getActions();
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r9.hasNext()) {
                    if (((DialogAction) obj2).getStyle() == DialogAction.Style.Normal) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair7 = new Pair(arrayList, arrayList2);
                c25613qMo31819i.mo31830t(pair7);
                objMo31795A = pair7;
            }
            Pair pair8 = (Pair) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            List list6 = (List) pair8.component1();
            List list7 = (List) pair8.component2();
            c25613qMo31819i.mo31810P(5004770);
            zMo31809O2 = c25613qMo31819i.mo31809O(dialogRequest);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            obj = objMo31795A6;
            if (!zMo31809O2) {
                List<DialogTextField> textFields4 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(C10077p.m14397A(textFields4, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new C19635e(initialText), dialogTextField));
                }
                c25613qMo31819i.mo31830t(arrayList3);
                obj = arrayList3;
            } else {
                List<DialogTextField> textFields5 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(C10077p.m14397A(textFields5, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new C19635e(initialText), dialogTextField));
                }
                c25613qMo31819i.mo31830t(arrayList3);
                obj = arrayList3;
            }
            list = (List) obj;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1746271574);
            boolean zMo31797C4 = c25613qMo31819i.mo31797C(list);
            i13 = i12 & 112;
            if (i13 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zMo31797C = zMo31797C4 | z10 | c25613qMo31819i.mo31797C(dialogRequest);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (!zMo31797C) {
                objMo31795A2 = new C16240e(list, onComplete, dialogRequest, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16240e(list, onComplete, dialogRequest, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM28181a3 = C21436c1.m28181a(interfaceC4280i3, "apple-dialog");
            c25613qMo31819i.mo31810P(5004770);
            if (i13 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (!z11) {
                objMo31795A3 = new C3869Y(onComplete, 4);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new C3869Y(onComplete, 4);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25613q c25613q4 = c25613qMo31819i;
            C24149n.m30406a((InterfaceC21222a) objMo31795A3, C1853i.m3073c(2029332664, true, new C162208(list6, interfaceC21233l3), c25613qMo31819i), interfaceC4280iM28181a3, C1853i.m3073c(1243334774, true, new C162219(list7, interfaceC21233l3), c25613qMo31819i), C1853i.m3073c(457336884, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    String title = dialogRequest.getTitle();
                    InterfaceC4280i interfaceC4280iM28181a4 = C21436c1.m28181a(InterfaceC4280i.a.f14547a, "apple-dialog-title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    C23995S5.m30325b(title, interfaceC4280iM28181a4, aMSUIKitTheme.getColorScheme(interfaceC25604n2, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n2, 6).getSubhead(), interfaceC25604n2, 48, 0, 131064);
                }
            }, c25613qMo31819i), C1853i.m3073c(64337939, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[DialogTextField.KeyboardType.values().length];
                        try {
                            iArr[DialogTextField.KeyboardType.Alphanumeric.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DialogTextField.KeyboardType.Email.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[DialogTextField.KeyboardType.Numeric.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i15) {
                    List<Pair<C19635e, DialogTextField>> list8;
                    int i16;
                    char c10;
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                    if ((i15 & 3) == 2 && interfaceC25604n3.mo31820j()) {
                        interfaceC25604n3.mo31803I();
                        return;
                    }
                    DialogRequest dialogRequest2 = dialogRequest;
                    List<Pair<C19635e, DialogTextField>> list9 = list;
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n3, 0);
                    int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n3);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n3.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n3.mo31801G();
                    if (interfaceC25604n3.mo31817g()) {
                        interfaceC25604n3.mo31802H(aVar2);
                    } else {
                        interfaceC25604n3.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                    C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                    String message = dialogRequest2.getMessage();
                    interfaceC25604n3.mo31810P(-619804453);
                    if (message == null) {
                        list8 = list9;
                        i16 = 6;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        list8 = list9;
                        i16 = 6;
                        C23995S5.m30325b(message, null, aMSUIKitTheme.getColorScheme(interfaceC25604n3, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC25604n3, 6).getSubhead(), interfaceC25604n2, 0, 0, 131066);
                        interfaceC25604n3 = interfaceC25604n2;
                    }
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31810P(-619794391);
                    for (Pair<C19635e, DialogTextField> pair9 : list8) {
                        C19635e c19635eComponent1 = pair9.component1();
                        final DialogTextField dialogTextFieldComponent2 = pair9.component2();
                        int i17 = 1;
                        C1852h c1852hM3073c = C1853i.m3073c(-677316230, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                            @Override // p803oi.InterfaceC21237p
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n4, Integer num) {
                                invoke(interfaceC25604n4, num.intValue());
                                return Unit.f64582a;
                            }

                            public final void invoke(InterfaceC25604n interfaceC25604n4, int i18) {
                                if ((i18 & 3) == 2 && interfaceC25604n4.mo31820j()) {
                                    interfaceC25604n4.mo31803I();
                                    return;
                                }
                                String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                if (placeholder == null) {
                                    return;
                                }
                                AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                C23995S5.m30325b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC25604n4, 6).getAppleColorScheme().m32806getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC25604n4, 6).getSubhead(), interfaceC25604n4, 0, 0, 131066);
                            }
                        }, interfaceC25604n3);
                        int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                        if (i18 == 1) {
                            c10 = 3;
                        } else if (i18 != 2) {
                            c10 = 3;
                            if (i18 != 3) {
                                throw new C8537n();
                            }
                            i17 = 3;
                        } else {
                            c10 = 3;
                            i17 = i16;
                        }
                        int i19 = 0;
                        C9638T0 c9638t0 = new C9638T0(i19, i17, i19, C13449BR.elapsedTimeFormatted);
                        if (dialogTextFieldComponent2.getIsSecure()) {
                            interfaceC25604n3.mo31810P(-2032700238);
                            C24007U3.m30347a(c19635eComponent1, null, false, null, null, c1852hM3073c, 0, (char) 0, c9638t0, null, null, null, interfaceC25604n3, 1572864);
                            interfaceC25604n3.mo31804J();
                        } else {
                            interfaceC25604n3.mo31810P(-2032453416);
                            C23926I5.m30290b(c19635eComponent1, null, false, null, null, c1852hM3073c, c9638t0, null, null, null, null, null, interfaceC25604n3, 12582912);
                            interfaceC25604n2.mo31804J();
                            interfaceC25604n3 = interfaceC25604n2;
                        }
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31831u();
                }
            }, c25613qMo31819i), null, 0L, 0L, 0L, 0L, 0.0f, properties, c25613q4, 1772592, (i12 << 3) & 7168, 8080);
            interfaceC4280i4 = interfaceC4280i3;
            c25613q = c25613q4;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.ui.components.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj4).intValue();
                    DialogRequest dialogRequest2 = dialogRequest;
                    InterfaceC21233l interfaceC21233l4 = onComplete;
                    C5684H c5684h = properties;
                    int i15 = i10;
                    int i16 = i11;
                    return AppleDialogKt.AppleDialog$lambda$13(dialogRequest2, interfaceC21233l4, c5684h, interfaceC4280i4, i15, i16, (InterfaceC25604n) obj3, iIntValue);
                }
            };
        }
    }
}
