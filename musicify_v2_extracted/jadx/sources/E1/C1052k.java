package E1;

import J3.C1366x;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: E1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1052k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3134c;

    public /* synthetic */ C1052k(Object obj, int i10, Object obj2) {
        this.f3132a = i10;
        this.f3133b = obj;
        this.f3134c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String strConcat;
        StringBuilder sb2;
        int i10;
        Object obj2 = this.f3133b;
        Object obj3 = this.f3134c;
        switch (this.f3132a) {
            case 0:
                InterfaceC1051j interfaceC1051j = (InterfaceC1051j) obj;
                StringBuilder sbC = G3.f.c(((InterfaceC1051j) obj2) == interfaceC1051j ? " > " : "   ");
                ((C1053l) obj3).getClass();
                if (!(interfaceC1051j instanceof C1043b)) {
                    if (interfaceC1051j instanceof H) {
                        sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
                        H h3 = (H) interfaceC1051j;
                        sb2.append(h3.f3065a.f86347b.length());
                        sb2.append(", newCursorPosition=");
                        i10 = h3.f3066b;
                    } else if (interfaceC1051j instanceof G) {
                        strConcat = ((G) interfaceC1051j).toString();
                    } else if (interfaceC1051j instanceof C1049h) {
                        strConcat = ((C1049h) interfaceC1051j).toString();
                    } else if (interfaceC1051j instanceof C1050i) {
                        strConcat = ((C1050i) interfaceC1051j).toString();
                    } else if (interfaceC1051j instanceof I) {
                        strConcat = ((I) interfaceC1051j).toString();
                    } else if (interfaceC1051j instanceof C1055n) {
                        ((C1055n) interfaceC1051j).getClass();
                        strConcat = "FinishComposingTextCommand()";
                    } else if (interfaceC1051j instanceof C1042a) {
                        ((C1042a) interfaceC1051j).getClass();
                        strConcat = "BackspaceCommand()";
                    } else if (interfaceC1051j instanceof C1062v) {
                        ((C1062v) interfaceC1051j).getClass();
                        strConcat = "MoveCursorCommand(amount=0)";
                    } else if (interfaceC1051j instanceof C1048g) {
                        ((C1048g) interfaceC1051j).getClass();
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strI = kotlin.jvm.internal.G.f62970a.b(interfaceC1051j.getClass()).i();
                        if (strI == null) {
                            strI = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strI);
                    }
                    sbC.append(strConcat);
                    return sbC.toString();
                }
                sb2 = new StringBuilder("CommitTextCommand(text.length=");
                C1043b c1043b = (C1043b) interfaceC1051j;
                sb2.append(c1043b.f3107a.f86347b.length());
                sb2.append(", newCursorPosition=");
                i10 = c1043b.f3108b;
                strConcat = C1366x.d(sb2, i10, ')');
                sbC.append(strConcat);
                return sbC.toString();
            case 1:
                androidx.work.b bVar = (androidx.work.b) obj2;
                String str = (String) obj3;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET output=? WHERE id=?");
                try {
                    androidx.work.b bVar2 = androidx.work.b.f34062b;
                    cVarJ0.A(1, androidx.work.b.C0407b.c(bVar));
                    cVarJ0.J(2, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            default:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$0((MediatorLiveData) obj2, (PlayerLyricsViewModel) obj3, (Boolean) obj);
        }
    }
}
