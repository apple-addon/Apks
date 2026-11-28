package com.apple.mediaservices.amsuikit.ui.components;

import N5.Y;
import Nj.K;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2050b1;
import S1.H;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.dialoghandling.DialogTextField;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.C4331w;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p024b0.T0;
import p291o1.InterfaceC5563g;
import p312p1.C5651c1;
import p446w0.C6456n;
import p446w0.I5;
import p446w0.L;
import p446w0.S5;
import p446w0.U3;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u000f\u001aC\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"", MimeTypes.BASE_TYPE_TEXT, "Lkotlin/Function0;", "", "onDismiss", "LO0/i;", "modifier", "AppleDialog", "(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "onComplete", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V", "LS1/H;", "properties", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "dialogAction", "onClick", "DialogActionButton", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V", "AppleDialogPreview", "(Lz0/n;I)V", "AppleDialogPreviewTextFields", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppleDialogKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.a<Unit> $onDismiss;

        public AnonymousClass2(p308oi.a<Unit> aVar) {
            this.$onDismiss = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.a aVar) {
            aVar.invoke();
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            interfaceC6988n.P(5004770);
            boolean zO = interfaceC6988n.O(this.$onDismiss);
            final p308oi.a<Unit> aVar = this.$onDismiss;
            Object objA = interfaceC6988n.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.h
                    @Override // p308oi.a
                    public final Object invoke() {
                        return AppleDialogKt.AnonymousClass2.invoke$lambda$1$lambda$0(aVar);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            L.c((p308oi.a) objA, null, false, null, null, null, ComposableSingletons$AppleDialogKt.INSTANCE.m420getLambda$238106383$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$8, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass8 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ p308oi.l<DialogAction, Unit> $doComplete;
        final /* synthetic */ List<DialogAction> $normalButtons;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(List<DialogAction> list, p308oi.l<? super DialogAction, Unit> lVar) {
            this.$normalButtons = list;
            this.$doComplete = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.l lVar, DialogAction dialogAction) {
            lVar.invoke(dialogAction);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            for (final DialogAction dialogAction : this.$normalButtons) {
                interfaceC6988n.P(-1633490746);
                boolean zO = interfaceC6988n.O(this.$doComplete) | interfaceC6988n.C(dialogAction);
                final p308oi.l<DialogAction, Unit> lVar = this.$doComplete;
                Object objA = interfaceC6988n.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.i
                        @Override // p308oi.a
                        public final Object invoke() {
                            return AppleDialogKt.AnonymousClass8.invoke$lambda$1$lambda$0(lVar, dialogAction);
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                AppleDialogKt.DialogActionButton(dialogAction, (p308oi.a) objA, interfaceC6988n, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$9, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass9 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ List<DialogAction> $cancelButtons;
        final /* synthetic */ p308oi.l<DialogAction, Unit> $doComplete;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass9(List<DialogAction> list, p308oi.l<? super DialogAction, Unit> lVar) {
            this.$cancelButtons = list;
            this.$doComplete = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(p308oi.l lVar, DialogAction dialogAction) {
            lVar.invoke(dialogAction);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            for (final DialogAction dialogAction : this.$cancelButtons) {
                interfaceC6988n.P(-1633490746);
                boolean zO = interfaceC6988n.O(this.$doComplete) | interfaceC6988n.C(dialogAction);
                final p308oi.l<DialogAction, Unit> lVar = this.$doComplete;
                Object objA = interfaceC6988n.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            return AppleDialogKt.AnonymousClass9.invoke$lambda$1$lambda$0(lVar, dialogAction);
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                AppleDialogKt.DialogActionButton(dialogAction, (p308oi.a) objA, interfaceC6988n, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ DialogRequest $dialogRequest;

        public AnonymousClass1(DialogRequest dialogRequest) {
            this.$dialogRequest = dialogRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Expected it) {
            kotlin.jvm.internal.l.g(it, "it");
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            DialogRequest dialogRequest = this.$dialogRequest;
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new k();
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            AppleDialogKt.AppleDialog(dialogRequest, (p308oi.l<? super Expected<DialogResult>, Unit>) objA, (O0.i) null, interfaceC6988n, 48, 4);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialogPreviewTextFields$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C43401 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        final /* synthetic */ DialogRequest $dialogRequest;
        final /* synthetic */ InterfaceC7000t0<String> $resultDisplay;
        final /* synthetic */ InterfaceC7000t0<Boolean> $showDialog;

        public C43401(InterfaceC7000t0<Boolean> interfaceC7000t0, DialogRequest dialogRequest, InterfaceC7000t0<String> interfaceC7000t1) {
            this.$showDialog = interfaceC7000t0;
            this.$dialogRequest = dialogRequest;
            this.$resultDisplay = interfaceC7000t1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Expected result) {
            List<String> textFields;
            DialogAction selectedAction;
            kotlin.jvm.internal.l.g(result, "result");
            DialogResult dialogResult = (DialogResult) result.getOrNull();
            String strJ0 = null;
            String title = (dialogResult == null || (selectedAction = dialogResult.getSelectedAction()) == null) ? null : selectedAction.getTitle();
            if (dialogResult != null && (textFields = dialogResult.getTextFields()) != null) {
                strJ0 = p042bi.v.j0(textFields, "\n", null, null, new l(), 30);
            }
            interfaceC7000t0.setValue("button=" + title + "\nfields:\n" + strJ0);
            interfaceC7000t1.setValue(Boolean.FALSE);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invoke$lambda$5$lambda$2$lambda$1$lambda$0(String it) {
            kotlin.jvm.internal.l.g(it, "it");
            return "\"" + it + '\"';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(InterfaceC7000t0 interfaceC7000t0) {
            interfaceC7000t0.setValue(Boolean.TRUE);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.$showDialog;
            DialogRequest dialogRequest = this.$dialogRequest;
            final InterfaceC7000t0<String> interfaceC7000t1 = this.$resultDisplay;
            O0.i.a aVar = O0.i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar2);
            } else {
                interfaceC6988n.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
            Object obj = InterfaceC6988n.a.f86081a;
            if (zBooleanValue) {
                interfaceC6988n.P(-1656795802);
                interfaceC6988n.P(-1633490746);
                boolean zO = interfaceC6988n.O(interfaceC7000t1) | interfaceC6988n.O(interfaceC7000t0);
                Object objA = interfaceC6988n.A();
                if (zO || objA == obj) {
                    objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.ui.components.m
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            return AppleDialogKt.C43401.invoke$lambda$5$lambda$2$lambda$1(interfaceC7000t1, interfaceC7000t0, (Expected) obj2);
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                AppleDialogKt.AppleDialog(dialogRequest, (p308oi.l<? super Expected<DialogResult>, Unit>) objA, (O0.i) null, interfaceC6988n, 0, 4);
                interfaceC6988n.J();
            } else {
                interfaceC6988n.P(-1656291184);
                interfaceC6988n.P(5004770);
                boolean zO2 = interfaceC6988n.O(interfaceC7000t0);
                Object objA2 = interfaceC6988n.A();
                if (zO2 || objA2 == obj) {
                    objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.n
                        @Override // p308oi.a
                        public final Object invoke() {
                            return AppleDialogKt.C43401.invoke$lambda$5$lambda$4$lambda$3(interfaceC7000t0);
                        }
                    };
                    interfaceC6988n.t(objA2);
                }
                interfaceC6988n.J();
                L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$99587204$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
                interfaceC6988n.J();
            }
            S5.b(interfaceC7000t1.getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
            interfaceC6988n.u();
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
    public static final void AppleDialog(final String text, p308oi.a<Unit> onDismiss, O0.i iVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        boolean z10;
        Object objA;
        C6994q c6994q;
        O0.i iVar3;
        S0 s0A0;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-1932733866);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onDismiss) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                if (i13 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                c6994qI.P(5004770);
                if ((i12 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA = c6994qI.A();
                if (z10 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C4346c(0, onDismiss);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C6456n.a((p308oi.a) objA, H0.i.c(1036059406, true, new AnonymousClass2(onDismiss), c6994qI), iVar2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), H0.i.c(-66702487, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i14) {
                        if ((i14 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        String str = text;
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        S5.b(str, null, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubheadEmph(), interfaceC6988n2, 0, 0, 131066);
                    }
                }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, null, c6994q, (i12 & 896) | 1772592, 0, 16272);
            } else {
                c6994qI.I();
                c6994q = c6994qI;
            }
            iVar3 = iVar2;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new com.apple.mediaservices.amsuikit.pageview.a(text, onDismiss, iVar3, i10, i11, 1);
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            if (i13 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            c6994qI.P(5004770);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            if (z10) {
                objA = new C4346c(0, onDismiss);
                c6994qI.t(objA);
            } else {
                objA = new C4346c(0, onDismiss);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6456n.a((p308oi.a) objA, H0.i.c(1036059406, true, new AnonymousClass2(onDismiss), c6994qI), iVar2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), H0.i.c(-66702487, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String str = text;
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(str, null, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubheadEmph(), interfaceC6988n2, 0, 0, 131066);
                }
            }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, null, c6994q, (i12 & 896) | 1772592, 0, 16272);
        } else {
            if (i13 != 0) {
                iVar2 = O0.i.a.f14365a;
            }
            c6994qI.P(5004770);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objA = c6994qI.A();
            if (z10) {
                objA = new C4346c(0, onDismiss);
                c6994qI.t(objA);
            } else {
                objA = new C4346c(0, onDismiss);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6456n.a((p308oi.a) objA, H0.i.c(1036059406, true, new AnonymousClass2(onDismiss), c6994qI), iVar2, null, ComposableSingletons$AppleDialogKt.INSTANCE.getLambda$1871836810$AMSUIKit_release(), H0.i.c(-66702487, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.3
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i14) {
                    if ((i14 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String str = text;
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(str, null, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubheadEmph(), interfaceC6988n2, 0, 0, 131066);
                }
            }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, null, c6994q, (i12 & 896) | 1772592, 0, 16272);
        }
        iVar3 = iVar2;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.mediaservices.amsuikit.pageview.a(text, onDismiss, iVar3, i10, i11, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$1$lambda$0(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$10$lambda$9(List list, p308oi.l lVar, DialogRequest dialogRequest, DialogAction button) {
        kotlin.jvm.internal.l.g(button, "button");
        List list2 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((p213k0.e) ((Pair) it.next()).getFirst()).b().f61738c.toString());
        }
        lVar.invoke(DialogResult.INSTANCE.make(dialogRequest, button.getIdentifier(), arrayList));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$12$lambda$11(p308oi.l lVar) {
        lVar.invoke(Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "user cancelled dialog", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null)));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$13(DialogRequest dialogRequest, p308oi.l lVar, H h3, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AppleDialog(dialogRequest, lVar, h3, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$2(String str, p308oi.a aVar, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AppleDialog(str, (p308oi.a<Unit>) aVar, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialog$lambda$3(DialogRequest dialogRequest, p308oi.l lVar, O0.i iVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AppleDialog(dialogRequest, (p308oi.l<? super Expected<DialogResult>, Unit>) lVar, iVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    private static final void AppleDialogPreview(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1179716792);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSKit.INSTANCE.init();
            DialogRequest dialogRequest = new DialogRequest("title", "message", null, null, 8, null);
            dialogRequest.setActions(p042bi.o.t(new DialogAction("ok", ""), new DialogAction("cancel", DialogAction.Style.Cancel, "")));
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(2088467828, true, new AnonymousClass1(dialogRequest), c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return AppleDialogKt.AppleDialogPreview$lambda$18(i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialogPreview$lambda$18(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        AppleDialogPreview(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    private static final void AppleDialogPreviewTextFields(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1208969966);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSKit.INSTANCE.init();
            DialogTextField dialogTextField = new DialogTextField(DialogTextField.KeyboardType.Email, false, "email", null, 1L);
            DialogTextField.KeyboardType keyboardType = DialogTextField.KeyboardType.Alphanumeric;
            DialogRequest dialogRequest = new DialogRequest("title", "message", null, p042bi.o.t(dialogTextField, new DialogTextField(keyboardType, false, "alphanumeric", null, 2L), new DialogTextField(DialogTextField.KeyboardType.Numeric, false, "numeric", null, 3L), new DialogTextField(keyboardType, false, "prefilled value", "prefilled", 4L), new DialogTextField(keyboardType, true, "secure", null, 5L)));
            dialogRequest.setActions(p042bi.o.t(new DialogAction("ok", ""), new DialogAction("cancel", DialogAction.Style.Cancel, "")));
            Object[] objArr = new Object[0];
            c6994qI.P(1849434622);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Qa.a(4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            Object[] objArr2 = new Object[0];
            c6994qI.P(1849434622);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new Qa.b(5);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, H0.i.c(667044558, true, new C43401((InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, c6994qI, 48), dialogRequest, interfaceC7000t0), c6994qI), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4331w(i10, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 AppleDialogPreviewTextFields$lambda$20$lambda$19() {
        return C4.f.h("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC7000t0 AppleDialogPreviewTextFields$lambda$22$lambda$21() {
        return C4.f.h(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppleDialogPreviewTextFields$lambda$23(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        AppleDialogPreviewTextFields(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DialogActionButton(final DialogAction dialogAction, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-1919934216);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(dialogAction) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (dialogAction == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C4344a(i10, 0, dialogAction, aVar);
                    return;
                }
                return;
            }
            c6994qI.P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new Vb.A(1, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            L.c((p308oi.a) objA, C5651c1.a(O0.i.a.f14365a, "apple-dialog-button"), false, null, null, null, H0.i.c(-1955933259, true, new p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.DialogActionButton.3
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC2050b1, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC2050b1 TextButton, InterfaceC6988n interfaceC6988n2, int i12) {
                    kotlin.jvm.internal.l.g(TextButton, "$this$TextButton");
                    if ((i12 & 17) == 16 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String title = dialogAction.getTitle();
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(title, null, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).m458getTintColor0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubheadEmph(), interfaceC6988n2, 0, 0, 131066);
                }
            }, c6994qI), c6994qI, 805306416, 508);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new C4347d(dialogAction, aVar, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$14(DialogAction dialogAction, p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        DialogActionButton(dialogAction, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$16$lambda$15(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DialogActionButton$lambda$17(DialogAction dialogAction, p308oi.a aVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        DialogActionButton(dialogAction, aVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void AppleDialog(DialogRequest dialogRequest, p308oi.l<? super Expected<DialogResult>, Unit> onComplete, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final DialogRequest dialogRequest2;
        final p308oi.l<? super Expected<DialogResult>, Unit> lVar;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(dialogRequest, "dialogRequest");
        kotlin.jvm.internal.l.g(onComplete, "onComplete");
        C6994q c6994qI = interfaceC6988n.i(599419271);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(dialogRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onComplete) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            lVar = onComplete;
            dialogRequest2 = dialogRequest;
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar3 = iVar;
            boolean z10 = false;
            AppleDialog(dialogRequest, onComplete, new H(7, z10, z10), iVar3, c6994qI, (i12 & 14) | BR.showDescription | (i12 & 112) | ((i12 << 3) & 7168), 0);
            dialogRequest2 = dialogRequest;
            lVar = onComplete;
            iVar2 = iVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    DialogRequest dialogRequest3 = dialogRequest2;
                    p308oi.l lVar2 = lVar;
                    int i14 = i10;
                    int i15 = i11;
                    return AppleDialogKt.AppleDialog$lambda$3(dialogRequest3, lVar2, iVar2, i14, i15, (InterfaceC6988n) obj, iIntValue);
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
    public static final void AppleDialog(final DialogRequest dialogRequest, final p308oi.l<? super Expected<DialogResult>, Unit> onComplete, final H properties, O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        O0.i iVar3;
        boolean zO;
        Object objA;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean zO2;
        ArrayList arrayList3;
        String initialText;
        Object obj;
        final List list;
        int i13;
        boolean z10;
        boolean zC;
        Object objA2;
        boolean z11;
        Object objA3;
        final O0.i iVar4;
        C6994q c6994q;
        S0 s0A0;
        kotlin.jvm.internal.l.g(dialogRequest, "dialogRequest");
        kotlin.jvm.internal.l.g(onComplete, "onComplete");
        kotlin.jvm.internal.l.g(properties, "properties");
        C6994q c6994qI = interfaceC6988n.i(1389993984);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(dialogRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onComplete) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(properties) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i12 & 1171) != 1170 && c6994qI.j()) {
                c6994qI.I();
                c6994q = c6994qI;
                iVar4 = iVar2;
            } else {
                if (i14 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                c6994qI.P(5004770);
                zO = c6994qI.O(dialogRequest);
                objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (!zO || objA == c0912a) {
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
                    c6994qI.t(pair);
                    objA = pair;
                }
                Pair pair2 = (Pair) objA;
                c6994qI.Y(false);
                List list2 = (List) pair2.component1();
                List list3 = (List) pair2.component2();
                c6994qI.P(5004770);
                zO2 = c6994qI.O(dialogRequest);
                Object objA4 = c6994qI.A();
                obj = objA4;
                if (!zO2 || objA4 == c0912a) {
                    List<DialogTextField> textFields = dialogRequest.getTextFields();
                    arrayList3 = new ArrayList(p042bi.p.A(textFields, 10));
                    for (DialogTextField dialogTextField : textFields) {
                        initialText = dialogTextField.getInitialText();
                        if (initialText == null) {
                            initialText = "";
                        }
                        arrayList3.add(new Pair(new p213k0.e(initialText), dialogTextField));
                    }
                    c6994qI.t(arrayList3);
                    obj = arrayList3;
                }
                list = (List) obj;
                c6994qI.Y(false);
                c6994qI.P(-1746271574);
                boolean zC2 = c6994qI.C(list);
                i13 = i12 & 112;
                if (i13 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = zC2 | z10 | c6994qI.C(dialogRequest);
                objA2 = c6994qI.A();
                if (!zC || objA2 == c0912a) {
                    objA2 = new C4348e(list, onComplete, dialogRequest, 0);
                    c6994qI.t(objA2);
                }
                p308oi.l lVar = (p308oi.l) objA2;
                c6994qI.Y(false);
                O0.i iVarA = C5651c1.a(iVar3, "apple-dialog");
                c6994qI.P(5004770);
                if (i13 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA3 = c6994qI.A();
                if (!z11 || objA3 == c0912a) {
                    objA3 = new Y(onComplete, 4);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                C6994q c6994q2 = c6994qI;
                C6456n.a((p308oi.a) objA3, H0.i.c(2029332664, true, new AnonymousClass8(list2, lVar), c6994qI), iVarA, H0.i.c(1243334774, true, new AnonymousClass9(list3, lVar), c6994qI), H0.i.c(457336884, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC6988n2.j()) {
                            interfaceC6988n2.I();
                            return;
                        }
                        String title = dialogRequest.getTitle();
                        O0.i iVarA2 = C5651c1.a(O0.i.a.f14365a, "apple-dialog-title");
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        S5.b(title, iVarA2, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubhead(), interfaceC6988n2, 48, 0, 131064);
                    }
                }, c6994qI), H0.i.c(64337939, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

                    @Override // p308oi.p
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                        invoke(interfaceC6988n2, num.intValue());
                        return Unit.f62964a;
                    }

                    public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                        List<Pair<p213k0.e, DialogTextField>> list4;
                        int i16;
                        char c10;
                        InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                        if ((i15 & 3) == 2 && interfaceC6988n3.j()) {
                            interfaceC6988n3.I();
                            return;
                        }
                        DialogRequest dialogRequest2 = dialogRequest;
                        List<Pair<p213k0.e, DialogTextField>> list5 = list;
                        O0.i.a aVar = O0.i.a.f14365a;
                        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
                        int iHashCode = Long.hashCode(interfaceC6988n3.m());
                        J0 j0Q = interfaceC6988n3.q();
                        O0.i iVarC = O0.h.c(aVar, interfaceC6988n3);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n3.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n3.G();
                        if (interfaceC6988n3.g()) {
                            interfaceC6988n3.H(aVar2);
                        } else {
                            interfaceC6988n3.r();
                        }
                        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                        H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                        String message = dialogRequest2.getMessage();
                        interfaceC6988n3.P(-619804453);
                        if (message == null) {
                            list4 = list5;
                            i16 = 6;
                        } else {
                            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                            list4 = list5;
                            i16 = 6;
                            S5.b(message, null, aMSUIKitTheme.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n3, 6).getSubhead(), interfaceC6988n2, 0, 0, 131066);
                            interfaceC6988n3 = interfaceC6988n2;
                        }
                        interfaceC6988n3.J();
                        interfaceC6988n3.P(-619794391);
                        for (Pair<p213k0.e, DialogTextField> pair3 : list4) {
                            p213k0.e eVarComponent1 = pair3.component1();
                            final DialogTextField dialogTextFieldComponent2 = pair3.component2();
                            int i17 = 1;
                            H0.h hVarC = H0.i.c(-677316230, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                                @Override // p308oi.p
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n4, Integer num) {
                                    invoke(interfaceC6988n4, num.intValue());
                                    return Unit.f62964a;
                                }

                                public final void invoke(InterfaceC6988n interfaceC6988n4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC6988n4.j()) {
                                        interfaceC6988n4.I();
                                        return;
                                    }
                                    String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                    if (placeholder == null) {
                                        return;
                                    }
                                    AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                    S5.b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC6988n4, 6).getAppleColorScheme().m501getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC6988n4, 6).getSubhead(), interfaceC6988n4, 0, 0, 131066);
                                }
                            }, interfaceC6988n3);
                            int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                            if (i18 == 1) {
                                c10 = 3;
                            } else if (i18 != 2) {
                                c10 = 3;
                                if (i18 != 3) {
                                    throw new p020ai.n();
                                }
                                i17 = 3;
                            } else {
                                c10 = 3;
                                i17 = i16;
                            }
                            int i19 = 0;
                            T0 t9 = new T0(i19, i17, i19, BR.elapsedTimeFormatted);
                            if (dialogTextFieldComponent2.getIsSecure()) {
                                interfaceC6988n3.P(-2032700238);
                                U3.a(eVarComponent1, null, false, null, null, hVarC, 0, (char) 0, t9, null, null, null, interfaceC6988n3, 1572864);
                                interfaceC6988n3.J();
                            } else {
                                interfaceC6988n3.P(-2032453416);
                                I5.b(eVarComponent1, null, false, null, null, hVarC, t9, null, null, null, null, null, interfaceC6988n3, 12582912);
                                interfaceC6988n2.J();
                                interfaceC6988n3 = interfaceC6988n2;
                            }
                        }
                        interfaceC6988n2.J();
                        interfaceC6988n2.u();
                    }
                }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, properties, c6994q2, 1772592, (i12 << 3) & 7168, 8080);
                iVar4 = iVar3;
                c6994q = c6994q2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.f
                    @Override // p308oi.p
                    public final Object invoke(Object obj3, Object obj4) {
                        int iIntValue = ((Integer) obj4).intValue();
                        DialogRequest dialogRequest2 = dialogRequest;
                        p308oi.l lVar2 = onComplete;
                        H h3 = properties;
                        int i15 = i10;
                        int i16 = i11;
                        return AppleDialogKt.AppleDialog$lambda$13(dialogRequest2, lVar2, h3, iVar4, i15, i16, (InterfaceC6988n) obj3, iIntValue);
                    }
                };
            }
        }
        i12 |= 3072;
        iVar2 = iVar;
        if ((i12 & 1171) != 1170) {
            if (i14 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            c6994qI.P(5004770);
            zO = c6994qI.O(dialogRequest);
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (!zO) {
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
                c6994qI.t(pair3);
                objA = pair3;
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
                c6994qI.t(pair4);
                objA = pair4;
            }
            Pair pair5 = (Pair) objA;
            c6994qI.Y(false);
            List list4 = (List) pair5.component1();
            List list5 = (List) pair5.component2();
            c6994qI.P(5004770);
            zO2 = c6994qI.O(dialogRequest);
            Object objA5 = c6994qI.A();
            obj = objA5;
            if (!zO2) {
                List<DialogTextField> textFields2 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(p042bi.p.A(textFields2, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new p213k0.e(initialText), dialogTextField));
                }
                c6994qI.t(arrayList3);
                obj = arrayList3;
            } else {
                List<DialogTextField> textFields3 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(p042bi.p.A(textFields3, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new p213k0.e(initialText), dialogTextField));
                }
                c6994qI.t(arrayList3);
                obj = arrayList3;
            }
            list = (List) obj;
            c6994qI.Y(false);
            c6994qI.P(-1746271574);
            boolean zC3 = c6994qI.C(list);
            i13 = i12 & 112;
            if (i13 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = zC3 | z10 | c6994qI.C(dialogRequest);
            objA2 = c6994qI.A();
            if (!zC) {
                objA2 = new C4348e(list, onComplete, dialogRequest, 0);
                c6994qI.t(objA2);
            } else {
                objA2 = new C4348e(list, onComplete, dialogRequest, 0);
                c6994qI.t(objA2);
            }
            p308oi.l lVar2 = (p308oi.l) objA2;
            c6994qI.Y(false);
            O0.i iVarA2 = C5651c1.a(iVar3, "apple-dialog");
            c6994qI.P(5004770);
            if (i13 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA3 = c6994qI.A();
            if (!z11) {
                objA3 = new Y(onComplete, 4);
                c6994qI.t(objA3);
            } else {
                objA3 = new Y(onComplete, 4);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C6994q c6994q3 = c6994qI;
            C6456n.a((p308oi.a) objA3, H0.i.c(2029332664, true, new AnonymousClass8(list4, lVar2), c6994qI), iVarA2, H0.i.c(1243334774, true, new AnonymousClass9(list5, lVar2), c6994qI), H0.i.c(457336884, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String title = dialogRequest.getTitle();
                    O0.i iVarA3 = C5651c1.a(O0.i.a.f14365a, "apple-dialog-title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(title, iVarA3, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubhead(), interfaceC6988n2, 48, 0, 131064);
                }
            }, c6994qI), H0.i.c(64337939, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                    List<Pair<p213k0.e, DialogTextField>> list6;
                    int i16;
                    char c10;
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    if ((i15 & 3) == 2 && interfaceC6988n3.j()) {
                        interfaceC6988n3.I();
                        return;
                    }
                    DialogRequest dialogRequest2 = dialogRequest;
                    List<Pair<p213k0.e, DialogTextField>> list7 = list;
                    O0.i.a aVar = O0.i.a.f14365a;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
                    int iHashCode = Long.hashCode(interfaceC6988n3.m());
                    J0 j0Q = interfaceC6988n3.q();
                    O0.i iVarC = O0.h.c(aVar, interfaceC6988n3);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n3.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n3.G();
                    if (interfaceC6988n3.g()) {
                        interfaceC6988n3.H(aVar2);
                    } else {
                        interfaceC6988n3.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                    H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                    String message = dialogRequest2.getMessage();
                    interfaceC6988n3.P(-619804453);
                    if (message == null) {
                        list6 = list7;
                        i16 = 6;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        list6 = list7;
                        i16 = 6;
                        S5.b(message, null, aMSUIKitTheme.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n3, 6).getSubhead(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n3 = interfaceC6988n2;
                    }
                    interfaceC6988n3.J();
                    interfaceC6988n3.P(-619794391);
                    for (Pair<p213k0.e, DialogTextField> pair6 : list6) {
                        p213k0.e eVarComponent1 = pair6.component1();
                        final DialogTextField dialogTextFieldComponent2 = pair6.component2();
                        int i17 = 1;
                        H0.h hVarC = H0.i.c(-677316230, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                            @Override // p308oi.p
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n4, Integer num) {
                                invoke(interfaceC6988n4, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC6988n interfaceC6988n4, int i18) {
                                if ((i18 & 3) == 2 && interfaceC6988n4.j()) {
                                    interfaceC6988n4.I();
                                    return;
                                }
                                String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                if (placeholder == null) {
                                    return;
                                }
                                AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                S5.b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC6988n4, 6).getAppleColorScheme().m501getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC6988n4, 6).getSubhead(), interfaceC6988n4, 0, 0, 131066);
                            }
                        }, interfaceC6988n3);
                        int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                        if (i18 == 1) {
                            c10 = 3;
                        } else if (i18 != 2) {
                            c10 = 3;
                            if (i18 != 3) {
                                throw new p020ai.n();
                            }
                            i17 = 3;
                        } else {
                            c10 = 3;
                            i17 = i16;
                        }
                        int i19 = 0;
                        T0 t9 = new T0(i19, i17, i19, BR.elapsedTimeFormatted);
                        if (dialogTextFieldComponent2.getIsSecure()) {
                            interfaceC6988n3.P(-2032700238);
                            U3.a(eVarComponent1, null, false, null, null, hVarC, 0, (char) 0, t9, null, null, null, interfaceC6988n3, 1572864);
                            interfaceC6988n3.J();
                        } else {
                            interfaceC6988n3.P(-2032453416);
                            I5.b(eVarComponent1, null, false, null, null, hVarC, t9, null, null, null, null, null, interfaceC6988n3, 12582912);
                            interfaceC6988n2.J();
                            interfaceC6988n3 = interfaceC6988n2;
                        }
                    }
                    interfaceC6988n2.J();
                    interfaceC6988n2.u();
                }
            }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, properties, c6994q3, 1772592, (i12 << 3) & 7168, 8080);
            iVar4 = iVar3;
            c6994q = c6994q3;
        } else {
            if (i14 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            c6994qI.P(5004770);
            zO = c6994qI.O(dialogRequest);
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            if (!zO) {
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
                c6994qI.t(pair6);
                objA = pair6;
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
                c6994qI.t(pair7);
                objA = pair7;
            }
            Pair pair8 = (Pair) objA;
            c6994qI.Y(false);
            List list6 = (List) pair8.component1();
            List list7 = (List) pair8.component2();
            c6994qI.P(5004770);
            zO2 = c6994qI.O(dialogRequest);
            Object objA6 = c6994qI.A();
            obj = objA6;
            if (!zO2) {
                List<DialogTextField> textFields4 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(p042bi.p.A(textFields4, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new p213k0.e(initialText), dialogTextField));
                }
                c6994qI.t(arrayList3);
                obj = arrayList3;
            } else {
                List<DialogTextField> textFields5 = dialogRequest.getTextFields();
                arrayList3 = new ArrayList(p042bi.p.A(textFields5, 10));
                while (r13.hasNext()) {
                    initialText = dialogTextField.getInitialText();
                    if (initialText == null) {
                        initialText = "";
                    }
                    arrayList3.add(new Pair(new p213k0.e(initialText), dialogTextField));
                }
                c6994qI.t(arrayList3);
                obj = arrayList3;
            }
            list = (List) obj;
            c6994qI.Y(false);
            c6994qI.P(-1746271574);
            boolean zC4 = c6994qI.C(list);
            i13 = i12 & 112;
            if (i13 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = zC4 | z10 | c6994qI.C(dialogRequest);
            objA2 = c6994qI.A();
            if (!zC) {
                objA2 = new C4348e(list, onComplete, dialogRequest, 0);
                c6994qI.t(objA2);
            } else {
                objA2 = new C4348e(list, onComplete, dialogRequest, 0);
                c6994qI.t(objA2);
            }
            p308oi.l lVar3 = (p308oi.l) objA2;
            c6994qI.Y(false);
            O0.i iVarA3 = C5651c1.a(iVar3, "apple-dialog");
            c6994qI.P(5004770);
            if (i13 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA3 = c6994qI.A();
            if (!z11) {
                objA3 = new Y(onComplete, 4);
                c6994qI.t(objA3);
            } else {
                objA3 = new Y(onComplete, 4);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C6994q c6994q4 = c6994qI;
            C6456n.a((p308oi.a) objA3, H0.i.c(2029332664, true, new AnonymousClass8(list6, lVar3), c6994qI), iVarA3, H0.i.c(1243334774, true, new AnonymousClass9(list7, lVar3), c6994qI), H0.i.c(457336884, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.10
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    String title = dialogRequest.getTitle();
                    O0.i iVarA4 = C5651c1.a(O0.i.a.f14365a, "apple-dialog-title");
                    AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                    S5.b(title, iVarA4, aMSUIKitTheme.getColorScheme(interfaceC6988n2, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n2, 6).getSubhead(), interfaceC6988n2, 48, 0, 131064);
                }
            }, c6994qI), H0.i.c(64337939, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.AppleDialog.11

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$WhenMappings */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i15) {
                    List<Pair<p213k0.e, DialogTextField>> list8;
                    int i16;
                    char c10;
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    if ((i15 & 3) == 2 && interfaceC6988n3.j()) {
                        interfaceC6988n3.I();
                        return;
                    }
                    DialogRequest dialogRequest2 = dialogRequest;
                    List<Pair<p213k0.e, DialogTextField>> list9 = list;
                    O0.i.a aVar = O0.i.a.f14365a;
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
                    int iHashCode = Long.hashCode(interfaceC6988n3.m());
                    J0 j0Q = interfaceC6988n3.q();
                    O0.i iVarC = O0.h.c(aVar, interfaceC6988n3);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n3.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n3.G();
                    if (interfaceC6988n3.g()) {
                        interfaceC6988n3.H(aVar2);
                    } else {
                        interfaceC6988n3.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                    H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                    String message = dialogRequest2.getMessage();
                    interfaceC6988n3.P(-619804453);
                    if (message == null) {
                        list8 = list9;
                        i16 = 6;
                    } else {
                        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                        list8 = list9;
                        i16 = 6;
                        S5.b(message, null, aMSUIKitTheme.getColorScheme(interfaceC6988n3, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(interfaceC6988n3, 6).getSubhead(), interfaceC6988n2, 0, 0, 131066);
                        interfaceC6988n3 = interfaceC6988n2;
                    }
                    interfaceC6988n3.J();
                    interfaceC6988n3.P(-619794391);
                    for (Pair<p213k0.e, DialogTextField> pair9 : list8) {
                        p213k0.e eVarComponent1 = pair9.component1();
                        final DialogTextField dialogTextFieldComponent2 = pair9.component2();
                        int i17 = 1;
                        H0.h hVarC = H0.i.c(-677316230, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt$AppleDialog$11$1$placeholder$1
                            @Override // p308oi.p
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n4, Integer num) {
                                invoke(interfaceC6988n4, num.intValue());
                                return Unit.f62964a;
                            }

                            public final void invoke(InterfaceC6988n interfaceC6988n4, int i18) {
                                if ((i18 & 3) == 2 && interfaceC6988n4.j()) {
                                    interfaceC6988n4.I();
                                    return;
                                }
                                String placeholder = dialogTextFieldComponent2.getPlaceholder();
                                if (placeholder == null) {
                                    return;
                                }
                                AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
                                S5.b(placeholder, null, aMSUIKitTheme2.getColorScheme(interfaceC6988n4, 6).getAppleColorScheme().m501getLabelTertiary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(interfaceC6988n4, 6).getSubhead(), interfaceC6988n4, 0, 0, 131066);
                            }
                        }, interfaceC6988n3);
                        int i18 = WhenMappings.$EnumSwitchMapping$0[dialogTextFieldComponent2.getKeyboardType().ordinal()];
                        if (i18 == 1) {
                            c10 = 3;
                        } else if (i18 != 2) {
                            c10 = 3;
                            if (i18 != 3) {
                                throw new p020ai.n();
                            }
                            i17 = 3;
                        } else {
                            c10 = 3;
                            i17 = i16;
                        }
                        int i19 = 0;
                        T0 t9 = new T0(i19, i17, i19, BR.elapsedTimeFormatted);
                        if (dialogTextFieldComponent2.getIsSecure()) {
                            interfaceC6988n3.P(-2032700238);
                            U3.a(eVarComponent1, null, false, null, null, hVarC, 0, (char) 0, t9, null, null, null, interfaceC6988n3, 1572864);
                            interfaceC6988n3.J();
                        } else {
                            interfaceC6988n3.P(-2032453416);
                            I5.b(eVarComponent1, null, false, null, null, hVarC, t9, null, null, null, null, null, interfaceC6988n3, 12582912);
                            interfaceC6988n2.J();
                            interfaceC6988n3 = interfaceC6988n2;
                        }
                    }
                    interfaceC6988n2.J();
                    interfaceC6988n2.u();
                }
            }, c6994qI), null, 0L, 0L, 0L, 0L, 0.0f, properties, c6994q4, 1772592, (i12 << 3) & 7168, 8080);
            iVar4 = iVar3;
            c6994q = c6994q4;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.ui.components.f
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj4).intValue();
                    DialogRequest dialogRequest2 = dialogRequest;
                    p308oi.l lVar4 = onComplete;
                    H h3 = properties;
                    int i15 = i10;
                    int i16 = i11;
                    return AppleDialogKt.AppleDialog$lambda$13(dialogRequest2, lVar4, h3, iVar4, i15, i16, (InterfaceC6988n) obj3, iIntValue);
                }
            };
        }
    }
}
