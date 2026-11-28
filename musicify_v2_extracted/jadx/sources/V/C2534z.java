package V;

import Pe.C1817a;
import V0.C2545k;
import android.location.Location;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.T1;
import p024b0.U1;
import p506z0.C0;
import p507z1.C7015c;
import p507z1.C7030s;

/* JADX INFO: renamed from: V.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2534z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23177c;

    public /* synthetic */ C2534z(Object obj, int i10, Object obj2) {
        this.f23175a = i10;
        this.f23176b = obj;
        this.f23177c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p507z1.Q q2;
        C7015c.d dVarC;
        C2545k c2545kJ;
        switch (this.f23175a) {
            case 0:
                S.c cVarB = ((S) this.f23176b).b(((Integer) obj).intValue());
                ?? r10 = cVarB.f23066b;
                ArrayList arrayList = new ArrayList(r10.size());
                int size = ((Collection) r10).size();
                int i10 = cVarB.f23065a;
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = (int) ((C2512c) r10.get(i12)).f23115a;
                    arrayList.add(new Pair(Integer.valueOf(i10), new O1.a(((B) this.f23177c).a(i11, i13))));
                    i10++;
                    i11 += i13;
                }
                return arrayList;
            case 1:
                V0.M m10 = (V0.M) obj;
                T1 t9 = (T1) this.f23176b;
                C7015c c7015c = t9.f34377b;
                C0 c10 = t9.f34376a;
                p507z1.Q q10 = (p507z1.Q) c10.getValue();
                if (!kotlin.jvm.internal.l.c(c7015c, q10 != null ? q10.f86313a.f86303a : null) || (q2 = (p507z1.Q) c10.getValue()) == null || (dVarC = T1.c((C7015c.d) this.f23177c, q2)) == null) {
                    c2545kJ = null;
                } else {
                    int i14 = dVarC.f86358b;
                    int i15 = dVarC.f86359c;
                    c2545kJ = q2.j(i14, i15);
                    U0.d dVarB = q2.b(i14);
                    int i16 = i15 - 1;
                    U0.d dVarB2 = q2.b(i16);
                    C7030s c7030s = q2.f86314b;
                    c2545kJ.C(((((long) Float.floatToRawIntBits(c7030s.d(i14) == c7030s.d(i16) ? Math.min(dVarB2.f21745a, dVarB.f21745a) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(dVarB.f21746b)) & 4294967295L)) ^ (-9223372034707292160L));
                }
                U1 u9 = c2545kJ != null ? new U1(c2545kJ) : null;
                if (u9 != null) {
                    m10.B1(u9);
                    m10.v0(true);
                }
                return Unit.f62964a;
            case 2:
                return EmojiDao_Impl.update$lambda$3((EmojiDao_Impl) this.f23176b, (Emoji[]) this.f23177c, (p295o5.a) obj);
            case 3:
                return ConcertHubLocationViewModel.fetchNearbyLocation$lambda$0((ConcertHubLocationViewModel) this.f23176b, (C1817a) this.f23177c, (Location) obj);
            case 4:
                ((p308oi.l) this.f23176b).invoke((p200j8.C) obj);
                com.apple.android.music.metrics.c.h((N8.q) this.f23177c, ClickEvent.ClickTargetType.listItem, ClickEvent.ClickActionType.SELECT, PlayerHttpDataSource.LOCATION_HEADER, null, null, null, null, null, null, 1008);
                return Unit.f62964a;
            default:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((p319p9.l) this.f23176b).f68194b.insert(_connection, (Iterable) this.f23177c);
                return Unit.f62964a;
        }
    }
}
