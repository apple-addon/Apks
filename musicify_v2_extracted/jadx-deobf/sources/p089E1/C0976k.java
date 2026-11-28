package p089E1;

import androidx.lifecycle.MediatorLiveData;
import androidx.work.C9553b;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;
import p195J3.C2533x;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: E1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0976k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3137a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3139c;

    public /* synthetic */ C0976k(Object obj, int i10, Object obj2) {
        this.f3137a = i10;
        this.f3138b = obj;
        this.f3139c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String strConcat;
        StringBuilder sb2;
        int i10;
        Object obj2 = this.f3138b;
        Object obj3 = this.f3139c;
        switch (this.f3137a) {
            case 0:
                InterfaceC0975j interfaceC0975j = (InterfaceC0975j) obj;
                StringBuilder sbM2562c = C1491f.m2562c(((InterfaceC0975j) obj2) == interfaceC0975j ? " > " : "   ");
                ((C0977l) obj3).getClass();
                if (!(interfaceC0975j instanceof C0967b)) {
                    if (interfaceC0975j instanceof C0948H) {
                        sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
                        C0948H c0948h = (C0948H) interfaceC0975j;
                        sb2.append(c0948h.f3068a.f88265b.length());
                        sb2.append(", newCursorPosition=");
                        i10 = c0948h.f3069b;
                    } else if (interfaceC0975j instanceof C0947G) {
                        strConcat = ((C0947G) interfaceC0975j).toString();
                    } else if (interfaceC0975j instanceof C0973h) {
                        strConcat = ((C0973h) interfaceC0975j).toString();
                    } else if (interfaceC0975j instanceof C0974i) {
                        strConcat = ((C0974i) interfaceC0975j).toString();
                    } else if (interfaceC0975j instanceof C0949I) {
                        strConcat = ((C0949I) interfaceC0975j).toString();
                    } else if (interfaceC0975j instanceof C0979n) {
                        ((C0979n) interfaceC0975j).getClass();
                        strConcat = "FinishComposingTextCommand()";
                    } else if (interfaceC0975j instanceof C0966a) {
                        ((C0966a) interfaceC0975j).getClass();
                        strConcat = "BackspaceCommand()";
                    } else if (interfaceC0975j instanceof C0987v) {
                        ((C0987v) interfaceC0975j).getClass();
                        strConcat = "MoveCursorCommand(amount=0)";
                    } else if (interfaceC0975j instanceof C0972g) {
                        ((C0972g) interfaceC0975j).getClass();
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strMo26515i = C19965G.f64588a.mo26494b(interfaceC0975j.getClass()).mo26515i();
                        if (strMo26515i == null) {
                            strMo26515i = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strMo26515i);
                    }
                    sbM2562c.append(strConcat);
                    return sbM2562c.toString();
                }
                sb2 = new StringBuilder("CommitTextCommand(text.length=");
                C0967b c0967b = (C0967b) interfaceC0975j;
                sb2.append(c0967b.f3111a.f88265b.length());
                sb2.append(", newCursorPosition=");
                i10 = c0967b.f3112b;
                strConcat = C2533x.m4043d(sb2, i10, ')');
                sbM2562c.append(strConcat);
                return sbM2562c.toString();
            case 1:
                C9553b c9553b = (C9553b) obj2;
                String str = (String) obj3;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET output=? WHERE id=?");
                try {
                    C9553b c9553b2 = C9553b.f34583b;
                    interfaceC21052cMo24558J0.mo13837A(1, C9553b.b.m13932c(c9553b));
                    interfaceC21052cMo24558J0.mo13840J(2, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0((MediatorLiveData) obj2, (PlayerLyricsViewModel) obj3, (Boolean) obj);
        }
    }
}
