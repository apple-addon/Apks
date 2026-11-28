package p580c9;

import bi.C10080s;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.icloud2.model.AbstractC12559a;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0720v;
import p282N8.InterfaceC3945q;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p756m0.C20429J;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C23901F1;
import p920w0.InterfaceC23960N4;
import p984z0.InterfaceC25547Q0;

/* JADX INFO: renamed from: c9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10161b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37203b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37204c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C10161b(InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l) {
        this.f37202a = 3;
        this.f37203b = interfaceC4052G;
        this.f37204c = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.l] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37202a) {
            case 0:
                return FamilyInfoViewModel.getPreferenceItems$lambda$16$lambda$14((InterfaceC21233l) this.f37203b, (AbstractC12559a.b) this.f37204c);
            case 1:
                ((InterfaceC21233l) this.f37203b).invoke((MediaEntity) this.f37204c);
                return Unit.f64582a;
            case 2:
                ((ConcertHubLocationPickerFragment.C12212d) this.f37203b).invoke();
                C13332c.m16937h((InterfaceC3945q) this.f37204c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
            case 3:
                C4101g.m6221c((InterfaceC4052G) this.f37203b, null, EnumC4056I.UNDISPATCHED, new C20429J((AbstractC18781i) this.f37204c, null), 1);
                return Unit.f64582a;
            default:
                C23901F1 c23901f1 = (C23901F1) this.f37204c;
                Object obj = c23901f1.f79930a;
                InterfaceC23960N4 interfaceC23960N4 = (InterfaceC23960N4) this.f37203b;
                if (!C19981l.m26521c(interfaceC23960N4, obj)) {
                    C10080s.m14407K(c23901f1.f79931b, new C0720v(interfaceC23960N4, 8));
                    InterfaceC25547Q0 interfaceC25547Q0 = c23901f1.f79932c;
                    if (interfaceC25547Q0 != null) {
                        interfaceC25547Q0.invalidate();
                    }
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C10161b(Object obj, int i10, Object obj2) {
        this.f37202a = i10;
        this.f37203b = obj;
        this.f37204c = obj2;
    }
}
