package p341Q5;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import com.apple.android.music.p586ui.modal.C15407X0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1709B;
import p292Nj.C4059J0;
import p295O1.C4298l;
import p334Pj.InterfaceC4694t;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Q5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4730c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15857b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15858c;

    public /* synthetic */ C4730c(TopNavigationEpoxyFragment topNavigationEpoxyFragment, C4059J0 c4059j0) {
        this.f15856a = 1;
        this.f15858c = topNavigationEpoxyFragment;
        this.f15857b = c4059j0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f15857b;
        Object obj3 = this.f15858c;
        switch (this.f15856a) {
            case 0:
                ((C4059J0) obj2).mo6132a(null);
                ((InterfaceC4694t) obj3).mo6950e((AbstractC4729b) obj);
                return Unit.f64582a;
            case 1:
                Throwable th2 = (Throwable) obj;
                int i10 = TopNavigationEpoxyFragment.f42705e;
                Handler handler = new Handler(Looper.getMainLooper());
                final C4059J0 c4059j0 = (C4059J0) obj2;
                final TopNavigationEpoxyFragment topNavigationEpoxyFragment = (TopNavigationEpoxyFragment) obj3;
                handler.post(new Runnable() { // from class: com.apple.android.music.common.fragment.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        topNavigationEpoxyFragment.f42709d.remove(c4059j0);
                    }
                });
                if (th2 == null) {
                    handler.post(new Runnable() { // from class: com.apple.android.music.common.fragment.B
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = TopNavigationEpoxyFragment.f42705e;
                            TopNavigationEpoxyFragment topNavigationEpoxyFragment2 = topNavigationEpoxyFragment;
                            if (topNavigationEpoxyFragment2.getContext() != null) {
                                topNavigationEpoxyFragment2.showLoader(false);
                                topNavigationEpoxyFragment2.showResponseErrorPage(true);
                            }
                        }
                    });
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 2:
                return EmojiGroupDao_Impl.delete$lambda$2((EmojiGroupDao_Impl) obj2, (EmojiGroup) obj3, (InterfaceC21050a) obj);
            case 3:
                C4298l c4298l = (C4298l) obj;
                InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) obj2;
                if (interfaceC25617r0.mo31950p() == 0 || ((int) (c4298l.f14589a & 4294967295L)) < interfaceC25617r0.mo31950p()) {
                    interfaceC25617r0.mo31949f((int) (c4298l.f14589a & 4294967295L));
                }
                int iMo31950p = ((int) (c4298l.f14589a & 4294967295L)) - interfaceC25617r0.mo31950p();
                ((InterfaceC21233l) obj3).invoke(Integer.valueOf(iMo31950p >= 0 ? iMo31950p : 0));
                return Unit.f64582a;
            default:
                String newValue = (String) obj;
                C19981l.m26525g(newValue, "newValue");
                StringBuilder sb2 = new StringBuilder();
                int length = newValue.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = newValue.charAt(i11);
                    if (Character.isDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                }
                String strM2886q0 = C1709B.m2886q0(4, sb2.toString());
                float f10 = C15407X0.f52198a;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj3;
                if (!strM2886q0.equals((String) interfaceC25623t0.getValue())) {
                    interfaceC25623t0.setValue(strM2886q0);
                    if (strM2886q0.length() == 4) {
                        ((InterfaceC21233l) obj2).invoke(strM2886q0);
                    }
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C4730c(Object obj, int i10, Object obj2) {
        this.f15856a = i10;
        this.f15857b = obj;
        this.f15858c = obj2;
    }
}
