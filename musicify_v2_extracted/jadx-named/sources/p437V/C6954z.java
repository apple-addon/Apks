package p437V;

import android.location.Location;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;
import p295O1.C4287a;
import p329Pe.C4617a;
import p419U0.C6544d;
import p438V0.C7000k;
import p438V0.InterfaceC6967M;
import p558b0.C9639T1;
import p558b0.C9642U1;
import p710j8.C19329C;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p815p9.C21545l;
import p984z0.C25512C0;
import p985z1.C25659Q;
import p985z1.C25672c;
import p985z1.C25688s;

/* JADX INFO: renamed from: V.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6954z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23475b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23476c;

    public /* synthetic */ C6954z(Object obj, int i10, Object obj2) {
        this.f23474a = i10;
        this.f23475b = obj;
        this.f23476c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C25659Q c25659q;
        C25672c.d dVarM13998c;
        C7000k c7000kM31979j;
        switch (this.f23474a) {
            case 0:
                C6917S.c cVarM9309b = ((C6917S) this.f23475b).m9309b(((Integer) obj).intValue());
                ?? r10 = cVarM9309b.f23361b;
                ArrayList arrayList = new ArrayList(r10.size());
                int size = ((Collection) r10).size();
                int i10 = cVarM9309b.f23360a;
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = (int) ((C6929c) r10.get(i12)).f23412a;
                    arrayList.add(new Pair(Integer.valueOf(i10), new C4287a(((C6901B) this.f23476c).m9299a(i11, i13))));
                    i10++;
                    i11 += i13;
                }
                return arrayList;
            case 1:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                C9639T1 c9639t1 = (C9639T1) this.f23475b;
                C25672c c25672c = c9639t1.f34904b;
                C25512C0 c25512c0 = c9639t1.f34903a;
                C25659Q c25659q2 = (C25659Q) c25512c0.getValue();
                if (!C19981l.m26521c(c25672c, c25659q2 != null ? c25659q2.f88231a.f88221a : null) || (c25659q = (C25659Q) c25512c0.getValue()) == null || (dVarM13998c = C9639T1.m13998c((C25672c.d) this.f23476c, c25659q)) == null) {
                    c7000kM31979j = null;
                } else {
                    int i14 = dVarM13998c.f88276b;
                    int i15 = dVarM13998c.f88277c;
                    c7000kM31979j = c25659q.m31979j(i14, i15);
                    C6544d c6544dM31971b = c25659q.m31971b(i14);
                    int i16 = i15 - 1;
                    C6544d c6544dM31971b2 = c25659q.m31971b(i16);
                    C25688s c25688s = c25659q.f88232b;
                    c7000kM31979j.mo9387C(((((long) Float.floatToRawIntBits(c25688s.m32039d(i14) == c25688s.m32039d(i16) ? Math.min(c6544dM31971b2.f22021a, c6544dM31971b.f22021a) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(c6544dM31971b.f22022b)) & 4294967295L)) ^ (-9223372034707292160L));
                }
                C9642U1 c9642u1 = c7000kM31979j != null ? new C9642U1(c7000kM31979j) : null;
                if (c9642u1 != null) {
                    interfaceC6967M.mo9339B1(c9642u1);
                    interfaceC6967M.mo9356v0(true);
                }
                return Unit.f64582a;
            case 2:
                return EmojiDao_Impl.update$lambda$3((EmojiDao_Impl) this.f23475b, (Emoji[]) this.f23476c, (InterfaceC21050a) obj);
            case 3:
                return ConcertHubLocationViewModel.fetchNearbyLocation$lambda$0((ConcertHubLocationViewModel) this.f23475b, (C4617a) this.f23476c, (Location) obj);
            case 4:
                ((InterfaceC21233l) this.f23475b).invoke((C19329C) obj);
                C13332c.m16937h((InterfaceC3945q) this.f23476c, ClickEvent.ClickTargetType.listItem, ClickEvent.ClickActionType.SELECT, PlayerHttpDataSource.LOCATION_HEADER, null, null, null, null, null, null, 1008);
                return Unit.f64582a;
            default:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C21545l) this.f23475b).f69881b.insert(_connection, (Iterable) this.f23476c);
                return Unit.f64582a;
        }
    }
}
