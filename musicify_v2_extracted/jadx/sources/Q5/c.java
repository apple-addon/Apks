package Q5;

import Gj.B;
import Nj.J0;
import Pj.t;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.ui.modal.X0;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15662c;

    public /* synthetic */ c(TopNavigationEpoxyFragment topNavigationEpoxyFragment, J0 j10) {
        this.f15660a = 1;
        this.f15662c = topNavigationEpoxyFragment;
        this.f15661b = j10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f15661b;
        Object obj3 = this.f15662c;
        switch (this.f15660a) {
            case 0:
                ((J0) obj2).a(null);
                ((t) obj3).e((b) obj);
                return Unit.f62964a;
            case 1:
                Throwable th2 = (Throwable) obj;
                int i10 = TopNavigationEpoxyFragment.f41512e;
                Handler handler = new Handler(Looper.getMainLooper());
                final J0 j10 = (J0) obj2;
                final TopNavigationEpoxyFragment topNavigationEpoxyFragment = (TopNavigationEpoxyFragment) obj3;
                handler.post(new Runnable() { // from class: com.apple.android.music.common.fragment.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        topNavigationEpoxyFragment.f41516d.remove(j10);
                    }
                });
                if (th2 == null) {
                    handler.post(new Runnable() { // from class: com.apple.android.music.common.fragment.B
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = TopNavigationEpoxyFragment.f41512e;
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
                return Unit.f62964a;
            case 2:
                return EmojiGroupDao_Impl.delete$lambda$2((EmojiGroupDao_Impl) obj2, (EmojiGroup) obj3, (p295o5.a) obj);
            case 3:
                O1.l lVar = (O1.l) obj;
                InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) obj2;
                if (interfaceC6996r0.p() == 0 || ((int) (lVar.f14406a & 4294967295L)) < interfaceC6996r0.p()) {
                    interfaceC6996r0.f((int) (lVar.f14406a & 4294967295L));
                }
                int iP = ((int) (lVar.f14406a & 4294967295L)) - interfaceC6996r0.p();
                ((l) obj3).invoke(Integer.valueOf(iP >= 0 ? iP : 0));
                return Unit.f62964a;
            default:
                String newValue = (String) obj;
                kotlin.jvm.internal.l.g(newValue, "newValue");
                StringBuilder sb2 = new StringBuilder();
                int length = newValue.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = newValue.charAt(i11);
                    if (Character.isDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                }
                String strQ0 = B.q0(4, sb2.toString());
                float f10 = X0.f50822a;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj3;
                if (!strQ0.equals((String) interfaceC7000t0.getValue())) {
                    interfaceC7000t0.setValue(strQ0);
                    if (strQ0.length() == 4) {
                        ((l) obj2).invoke(strQ0);
                    }
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ c(Object obj, int i10, Object obj2) {
        this.f15660a = i10;
        this.f15661b = obj;
        this.f15662c = obj2;
    }
}
