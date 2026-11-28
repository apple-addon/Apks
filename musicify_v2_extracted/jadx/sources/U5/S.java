package U5;

import E1.C1052k;
import F.AbstractC1097e;
import F.C1093a;
import I.a1;
import I.e1;
import I.f1;
import I.g1;
import M5.C1645e;
import M5.EnumC1641a;
import O.X0;
import O.z1;
import Qj.InterfaceC1832g;
import Qj.m0;
import S.P0;
import Sb.d6;
import androidx.room.AbstractC2971e;
import androidx.room.AbstractC2972f;
import androidx.room.C2976j;
import androidx.room.C2980n;
import androidx.room.C2981o;
import com.apple.android.music.library3.Q0;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22116b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f22117c = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<z> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, z zVar) {
            int i10;
            z entity = zVar;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            int i11 = 1;
            statement.J(1, entity.f22169a);
            statement.y(2, X.i(entity.f22170b));
            statement.J(3, entity.f22171c);
            statement.J(4, entity.f22172d);
            androidx.work.b bVar = androidx.work.b.f34062b;
            statement.A(5, androidx.work.b.C0407b.c(entity.f22173e));
            statement.A(6, androidx.work.b.C0407b.c(entity.f22174f));
            statement.y(7, entity.f22175g);
            statement.y(8, entity.f22176h);
            statement.y(9, entity.f22177i);
            statement.y(10, entity.f22179k);
            EnumC1641a backoffPolicy = entity.l;
            kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
            int i12 = X.a.f22125b[backoffPolicy.ordinal()];
            if (i12 == 1) {
                i10 = 0;
            } else {
                if (i12 != 2) {
                    throw new p020ai.n();
                }
                i10 = 1;
            }
            statement.y(11, i10);
            statement.y(12, entity.f22180m);
            statement.y(13, entity.f22181n);
            statement.y(14, entity.f22182o);
            statement.y(15, entity.f22183p);
            statement.y(16, entity.f22184q ? 1L : 0L);
            M5.A policy = entity.f22185r;
            kotlin.jvm.internal.l.g(policy, "policy");
            int i13 = X.a.f22127d[policy.ordinal()];
            if (i13 == 1) {
                i11 = 0;
            } else if (i13 != 2) {
                throw new p020ai.n();
            }
            statement.y(17, i11);
            statement.y(18, entity.f22186s);
            statement.y(19, entity.f22187t);
            statement.y(20, entity.f22188u);
            statement.y(21, entity.f22189v);
            statement.y(22, entity.w);
            String str = entity.f22190x;
            if (str == null) {
                statement.B(23);
            } else {
                statement.J(23, str);
            }
            Boolean bool = entity.f22191y;
            Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.B(24);
            } else {
                statement.y(24, numValueOf.intValue());
            }
            C1645e c1645e = entity.f22178j;
            statement.y(25, X.g(c1645e.f12255a));
            statement.A(26, X.b(c1645e.f12256b));
            statement.y(27, c1645e.f12257c ? 1L : 0L);
            statement.y(28, c1645e.f12258d ? 1L : 0L);
            statement.y(29, c1645e.f12259e ? 1L : 0L);
            statement.y(30, c1645e.f12260f ? 1L : 0L);
            statement.y(31, c1645e.f12261g);
            statement.y(32, c1645e.f12262h);
            statement.A(33, X.h(c1645e.f12263i));
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2971e<z> {
        @Override // androidx.room.AbstractC2971e
        public final void bind(p295o5.c statement, z zVar) {
            int i10;
            z entity = zVar;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            int i11 = 1;
            String str = entity.f22169a;
            statement.J(1, str);
            statement.y(2, X.i(entity.f22170b));
            statement.J(3, entity.f22171c);
            statement.J(4, entity.f22172d);
            androidx.work.b bVar = androidx.work.b.f34062b;
            statement.A(5, androidx.work.b.C0407b.c(entity.f22173e));
            statement.A(6, androidx.work.b.C0407b.c(entity.f22174f));
            statement.y(7, entity.f22175g);
            statement.y(8, entity.f22176h);
            statement.y(9, entity.f22177i);
            statement.y(10, entity.f22179k);
            EnumC1641a backoffPolicy = entity.l;
            kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
            int i12 = X.a.f22125b[backoffPolicy.ordinal()];
            if (i12 == 1) {
                i10 = 0;
            } else {
                if (i12 != 2) {
                    throw new p020ai.n();
                }
                i10 = 1;
            }
            statement.y(11, i10);
            statement.y(12, entity.f22180m);
            statement.y(13, entity.f22181n);
            statement.y(14, entity.f22182o);
            statement.y(15, entity.f22183p);
            statement.y(16, entity.f22184q ? 1L : 0L);
            M5.A policy = entity.f22185r;
            kotlin.jvm.internal.l.g(policy, "policy");
            int i13 = X.a.f22127d[policy.ordinal()];
            if (i13 == 1) {
                i11 = 0;
            } else if (i13 != 2) {
                throw new p020ai.n();
            }
            statement.y(17, i11);
            statement.y(18, entity.f22186s);
            statement.y(19, entity.f22187t);
            statement.y(20, entity.f22188u);
            statement.y(21, entity.f22189v);
            statement.y(22, entity.w);
            String str2 = entity.f22190x;
            if (str2 == null) {
                statement.B(23);
            } else {
                statement.J(23, str2);
            }
            Boolean bool = entity.f22191y;
            Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.B(24);
            } else {
                statement.y(24, numValueOf.intValue());
            }
            C1645e c1645e = entity.f22178j;
            statement.y(25, X.g(c1645e.f12255a));
            statement.A(26, X.b(c1645e.f12256b));
            statement.y(27, c1645e.f12257c ? 1L : 0L);
            statement.y(28, c1645e.f12258d ? 1L : 0L);
            statement.y(29, c1645e.f12259e ? 1L : 0L);
            statement.y(30, c1645e.f12260f ? 1L : 0L);
            statement.y(31, c1645e.f12261g);
            statement.y(32, c1645e.f12262h);
            statement.A(33, X.h(c1645e.f12263i));
            statement.J(34, str);
        }

        @Override // androidx.room.AbstractC2971e
        public final String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    public S(androidx.room.w wVar) {
        this.f22115a = wVar;
    }

    @Override // U5.A
    public final int A(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Number) p423ue.a.j(this.f22115a, false, true, new R4.i(id2, 3))).intValue();
    }

    @Override // U5.A
    public final int B() {
        return ((Number) p423ue.a.j(this.f22115a, true, false, new E1.K(4))).intValue();
    }

    public final void C(p295o5.a aVar, C1093a<String, List<androidx.work.b>> c1093a) {
        C1093a.c cVar = (C1093a.c) c1093a.keySet();
        C1093a c1093a2 = C1093a.this;
        if (c1093a2.isEmpty()) {
            return;
        }
        if (c1093a.f3590c > 999) {
            Bh.b.f(c1093a, new z1(this, 2, aVar));
            return;
        }
        StringBuilder sbC = G3.f.c("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        D1.b.c(c1093a2.f3590c, sbC);
        sbC.append(")");
        String string = sbC.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        p295o5.c cVarJ0 = aVar.J0(string);
        Iterator it = cVar.iterator();
        int i10 = 1;
        while (true) {
            AbstractC1097e abstractC1097e = (AbstractC1097e) it;
            if (!abstractC1097e.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            }
            cVarJ0.J(i10, (String) abstractC1097e.next());
            i10++;
        }
        int iE = Bi.e.e(cVarJ0, "work_spec_id");
        if (iE == -1) {
            cVarJ0.close();
            return;
        }
        while (cVarJ0.H0()) {
            List<androidx.work.b> list = c1093a.get(cVarJ0.y0(iE));
            if (list != null) {
                byte[] bArrI0 = cVarJ0.i0(0);
                androidx.work.b bVar = androidx.work.b.f34062b;
                list.add(androidx.work.b.C0407b.a(bArrI0));
            }
        }
        cVarJ0.close();
    }

    public final void D(p295o5.a aVar, C1093a<String, List<String>> c1093a) {
        C1093a.c cVar = (C1093a.c) c1093a.keySet();
        C1093a c1093a2 = C1093a.this;
        if (c1093a2.isEmpty()) {
            return;
        }
        if (c1093a.f3590c > 999) {
            Bh.b.f(c1093a, new P0(this, 2, aVar));
            return;
        }
        StringBuilder sbC = G3.f.c("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        D1.b.c(c1093a2.f3590c, sbC);
        sbC.append(")");
        String string = sbC.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        p295o5.c cVarJ0 = aVar.J0(string);
        Iterator it = cVar.iterator();
        int i10 = 1;
        while (true) {
            AbstractC1097e abstractC1097e = (AbstractC1097e) it;
            if (!abstractC1097e.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            }
            cVarJ0.J(i10, (String) abstractC1097e.next());
            i10++;
        }
        int iE = Bi.e.e(cVarJ0, "work_spec_id");
        if (iE == -1) {
            cVarJ0.close();
            return;
        }
        while (cVarJ0.H0()) {
            List<String> list = c1093a.get(cVarJ0.y0(iE));
            if (list != null) {
                list.add(cVarJ0.y0(0));
            }
        }
        cVarJ0.close();
    }

    @Override // U5.A
    public final void a(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22115a, false, true, new R4.k(id2, 1));
    }

    @Override // U5.A
    public final void b(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22115a, false, true, new M(id2, 0));
    }

    @Override // U5.A
    public final int c(final long j10, final String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Number) p423ue.a.j(this.f22115a, false, true, new p308oi.l() { // from class: U5.F
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                String str = id2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    cVarJ0.y(1, j11);
                    cVarJ0.J(2, str);
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            }
        })).intValue();
    }

    @Override // U5.A
    public final List<z> d(final long j10) {
        return (List) p423ue.a.j(this.f22115a, true, false, new p308oi.l() { // from class: U5.C
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    cVarJ0.y(1, j11);
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "state");
                    int iF3 = Bi.e.f(cVarJ0, "worker_class_name");
                    int iF4 = Bi.e.f(cVarJ0, "input_merger_class_name");
                    int iF5 = Bi.e.f(cVarJ0, "input");
                    int iF6 = Bi.e.f(cVarJ0, "output");
                    int iF7 = Bi.e.f(cVarJ0, "initial_delay");
                    int iF8 = Bi.e.f(cVarJ0, "interval_duration");
                    int iF9 = Bi.e.f(cVarJ0, "flex_duration");
                    int iF10 = Bi.e.f(cVarJ0, "run_attempt_count");
                    int iF11 = Bi.e.f(cVarJ0, "backoff_policy");
                    int iF12 = Bi.e.f(cVarJ0, "backoff_delay_duration");
                    int iF13 = Bi.e.f(cVarJ0, "last_enqueue_time");
                    int iF14 = Bi.e.f(cVarJ0, "minimum_retention_duration");
                    int iF15 = Bi.e.f(cVarJ0, "schedule_requested_at");
                    int iF16 = Bi.e.f(cVarJ0, "run_in_foreground");
                    int iF17 = Bi.e.f(cVarJ0, "out_of_quota_policy");
                    int iF18 = Bi.e.f(cVarJ0, "period_count");
                    int iF19 = Bi.e.f(cVarJ0, "generation");
                    int iF20 = Bi.e.f(cVarJ0, "next_schedule_time_override");
                    int iF21 = Bi.e.f(cVarJ0, "next_schedule_time_override_generation");
                    int iF22 = Bi.e.f(cVarJ0, DownloadService.KEY_STOP_REASON);
                    int iF23 = Bi.e.f(cVarJ0, "trace_tag");
                    int iF24 = Bi.e.f(cVarJ0, "backoff_on_system_interruptions");
                    int iF25 = Bi.e.f(cVarJ0, "required_network_type");
                    int iF26 = Bi.e.f(cVarJ0, "required_network_request");
                    int iF27 = Bi.e.f(cVarJ0, "requires_charging");
                    int iF28 = Bi.e.f(cVarJ0, "requires_device_idle");
                    int iF29 = Bi.e.f(cVarJ0, "requires_battery_not_low");
                    int iF30 = Bi.e.f(cVarJ0, "requires_storage_not_low");
                    int iF31 = Bi.e.f(cVarJ0, "trigger_content_update_delay");
                    int iF32 = Bi.e.f(cVarJ0, "trigger_max_content_delay");
                    int iF33 = Bi.e.f(cVarJ0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(iF);
                        int i10 = iF13;
                        int i11 = iF14;
                        M5.C.b bVarF = X.f((int) cVarJ0.n0(iF2));
                        String strY1 = cVarJ0.y0(iF3);
                        String strY2 = cVarJ0.y0(iF4);
                        byte[] bArrI0 = cVarJ0.i0(iF5);
                        androidx.work.b bVar = androidx.work.b.f34062b;
                        androidx.work.b bVarA = androidx.work.b.C0407b.a(bArrI0);
                        androidx.work.b bVarA2 = androidx.work.b.C0407b.a(cVarJ0.i0(iF6));
                        long jN0 = cVarJ0.n0(iF7);
                        long jN1 = cVarJ0.n0(iF8);
                        long jN2 = cVarJ0.n0(iF9);
                        int iN0 = (int) cVarJ0.n0(iF10);
                        int i12 = iF;
                        int i13 = iF2;
                        EnumC1641a enumC1641aC = X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(i10);
                        long jN5 = cVarJ0.n0(i11);
                        int i14 = iF15;
                        long jN6 = cVarJ0.n0(i14);
                        iF15 = i14;
                        int i15 = iF4;
                        int i16 = iF16;
                        int i17 = iF3;
                        boolean z10 = ((int) cVarJ0.n0(i16)) != 0;
                        int i18 = iF17;
                        int i19 = iF5;
                        M5.A aE = X.e((int) cVarJ0.n0(i18));
                        int i20 = iF18;
                        int iN1 = (int) cVarJ0.n0(i20);
                        int i21 = iF19;
                        int iN2 = (int) cVarJ0.n0(i21);
                        long jN7 = cVarJ0.n0(iF20);
                        int i22 = iF21;
                        int iN3 = (int) cVarJ0.n0(i22);
                        int i23 = iF22;
                        int iN4 = (int) cVarJ0.n0(i23);
                        int i24 = iF23;
                        Boolean boolValueOf = null;
                        String strY3 = cVarJ0.N(i24) ? null : cVarJ0.y0(i24);
                        int i25 = iF24;
                        Integer numValueOf = cVarJ0.N(i25) ? null : Integer.valueOf((int) cVarJ0.n0(i25));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        iF24 = i25;
                        int i26 = iF25;
                        Boolean bool = boolValueOf;
                        M5.s sVarD = X.d((int) cVarJ0.n0(i26));
                        int i27 = iF26;
                        androidx.work.impl.utils.h hVarJ = X.j(cVarJ0.i0(i27));
                        iF25 = i26;
                        int i28 = iF27;
                        boolean z11 = ((int) cVarJ0.n0(i28)) != 0;
                        iF27 = i28;
                        int i29 = iF28;
                        boolean z12 = ((int) cVarJ0.n0(i29)) != 0;
                        iF28 = i29;
                        int i30 = iF29;
                        boolean z13 = ((int) cVarJ0.n0(i30)) != 0;
                        iF29 = i30;
                        int i31 = iF30;
                        int i32 = iF31;
                        int i33 = iF32;
                        iF31 = i32;
                        int i34 = iF33;
                        arrayList.add(new z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(hVarJ, sVarD, z11, z12, z13, ((int) cVarJ0.n0(i31)) != 0, cVarJ0.n0(i32), cVarJ0.n0(i33), X.a(cVarJ0.i0(i34))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, bool));
                        iF33 = i34;
                        iF32 = i33;
                        iF30 = i31;
                        iF = i12;
                        iF3 = i17;
                        iF16 = i16;
                        iF13 = i10;
                        iF2 = i13;
                        iF18 = i20;
                        iF14 = i11;
                        iF5 = i19;
                        iF17 = i18;
                        iF19 = i21;
                        iF21 = i22;
                        iF22 = i23;
                        iF23 = i24;
                        iF26 = i27;
                        iF4 = i15;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // U5.A
    public final void e(int i10, String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22115a, false, true, new Ba.r(i10, 1, id2));
    }

    @Override // U5.A
    public final List<z> f() {
        return (List) p423ue.a.j(this.f22115a, true, false, new D(0));
    }

    @Override // U5.A
    public final List<String> g(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return (List) p423ue.a.j(this.f22115a, true, false, new H(name, 0));
    }

    @Override // U5.A
    public final M5.C.b h(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return (M5.C.b) p423ue.a.j(this.f22115a, true, false, new G(id2, 0));
    }

    @Override // U5.A
    public final z i(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return (z) p423ue.a.j(this.f22115a, true, false, new B(id2, 0));
    }

    @Override // U5.A
    public final int j(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Number) p423ue.a.j(this.f22115a, false, true, new I(id2, 0))).intValue();
    }

    @Override // U5.A
    public final List<String> k(String str) {
        return (List) p423ue.a.j(this.f22115a, true, false, new N(str, 0));
    }

    @Override // U5.A
    public final List<androidx.work.b> l(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return (List) p423ue.a.j(this.f22115a, true, false, new O(id2, 0));
    }

    @Override // U5.A
    public final List<z.c> m(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return (List) p423ue.a.j(this.f22115a, true, true, new X0(name, 2, this));
    }

    @Override // U5.A
    public final int n() {
        return ((Number) p423ue.a.j(this.f22115a, false, true, new g1(5))).intValue();
    }

    @Override // U5.A
    public final int o(M5.C.b state, String id2) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Number) p423ue.a.j(this.f22115a, false, true, new D1.h(state, 2, id2))).intValue();
    }

    @Override // U5.A
    public final List p() {
        return (List) p423ue.a.j(this.f22115a, true, false, new f1(1));
    }

    @Override // U5.A
    public final List<z.b> q(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        return (List) p423ue.a.j(this.f22115a, true, false, new Q(name, 0));
    }

    @Override // U5.A
    public final p116f5.f r() {
        e1 e1Var = new e1(3);
        androidx.room.w wVar = this.f22115a;
        C2976j invalidationTracker = wVar.getInvalidationTracker();
        String[] tables = (String[]) Arrays.copyOf(new String[]{"workspec"}, 1);
        invalidationTracker.getClass();
        kotlin.jvm.internal.l.g(tables, "tables");
        androidx.room.I i10 = invalidationTracker.f33753c;
        Pair<String[], int[]> pairG = i10.g(tables);
        String[] resolvedTableNames = pairG.component1();
        int[] tableIds = pairG.component2();
        kotlin.jvm.internal.l.g(resolvedTableNames, "resolvedTableNames");
        kotlin.jvm.internal.l.g(tableIds, "tableIds");
        InterfaceC1832g m0Var = new m0(new androidx.room.K(i10, tableIds, resolvedTableNames, null));
        C2981o c2981o = invalidationTracker.f33759i;
        C2980n c2980n = c2981o != null ? new C2980n(c2981o.f33782h, resolvedTableNames) : null;
        if (c2980n != null) {
            int i11 = Qj.O.f16010a;
            m0Var = new Rj.l(p042bi.n.K(new InterfaceC1832g[]{m0Var, c2980n}), p108ei.f.f57341a, -2, Pj.a.SUSPEND);
        }
        return new p116f5.f(Q0.g(m0Var, -1), wVar, e1Var);
    }

    @Override // U5.A
    public final List<z> s(final int i10) {
        return (List) p423ue.a.j(this.f22115a, true, false, new p308oi.l() { // from class: U5.E
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                int i11 = i10;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                try {
                    cVarJ0.y(1, i11);
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "state");
                    int iF3 = Bi.e.f(cVarJ0, "worker_class_name");
                    int iF4 = Bi.e.f(cVarJ0, "input_merger_class_name");
                    int iF5 = Bi.e.f(cVarJ0, "input");
                    int iF6 = Bi.e.f(cVarJ0, "output");
                    int iF7 = Bi.e.f(cVarJ0, "initial_delay");
                    int iF8 = Bi.e.f(cVarJ0, "interval_duration");
                    int iF9 = Bi.e.f(cVarJ0, "flex_duration");
                    int iF10 = Bi.e.f(cVarJ0, "run_attempt_count");
                    int iF11 = Bi.e.f(cVarJ0, "backoff_policy");
                    int iF12 = Bi.e.f(cVarJ0, "backoff_delay_duration");
                    int iF13 = Bi.e.f(cVarJ0, "last_enqueue_time");
                    int iF14 = Bi.e.f(cVarJ0, "minimum_retention_duration");
                    int iF15 = Bi.e.f(cVarJ0, "schedule_requested_at");
                    int iF16 = Bi.e.f(cVarJ0, "run_in_foreground");
                    int iF17 = Bi.e.f(cVarJ0, "out_of_quota_policy");
                    int iF18 = Bi.e.f(cVarJ0, "period_count");
                    int iF19 = Bi.e.f(cVarJ0, "generation");
                    int iF20 = Bi.e.f(cVarJ0, "next_schedule_time_override");
                    int iF21 = Bi.e.f(cVarJ0, "next_schedule_time_override_generation");
                    int iF22 = Bi.e.f(cVarJ0, DownloadService.KEY_STOP_REASON);
                    int iF23 = Bi.e.f(cVarJ0, "trace_tag");
                    int iF24 = Bi.e.f(cVarJ0, "backoff_on_system_interruptions");
                    int iF25 = Bi.e.f(cVarJ0, "required_network_type");
                    int iF26 = Bi.e.f(cVarJ0, "required_network_request");
                    int iF27 = Bi.e.f(cVarJ0, "requires_charging");
                    int iF28 = Bi.e.f(cVarJ0, "requires_device_idle");
                    int iF29 = Bi.e.f(cVarJ0, "requires_battery_not_low");
                    int iF30 = Bi.e.f(cVarJ0, "requires_storage_not_low");
                    int iF31 = Bi.e.f(cVarJ0, "trigger_content_update_delay");
                    int iF32 = Bi.e.f(cVarJ0, "trigger_max_content_delay");
                    int iF33 = Bi.e.f(cVarJ0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        String strY0 = cVarJ0.y0(iF);
                        int i12 = iF13;
                        int i13 = iF14;
                        M5.C.b bVarF = X.f((int) cVarJ0.n0(iF2));
                        String strY1 = cVarJ0.y0(iF3);
                        String strY2 = cVarJ0.y0(iF4);
                        byte[] bArrI0 = cVarJ0.i0(iF5);
                        androidx.work.b bVar = androidx.work.b.f34062b;
                        androidx.work.b bVarA = androidx.work.b.C0407b.a(bArrI0);
                        androidx.work.b bVarA2 = androidx.work.b.C0407b.a(cVarJ0.i0(iF6));
                        long jN0 = cVarJ0.n0(iF7);
                        long jN1 = cVarJ0.n0(iF8);
                        long jN2 = cVarJ0.n0(iF9);
                        int iN0 = (int) cVarJ0.n0(iF10);
                        int i14 = iF;
                        int i15 = iF2;
                        EnumC1641a enumC1641aC = X.c((int) cVarJ0.n0(iF11));
                        long jN3 = cVarJ0.n0(iF12);
                        long jN4 = cVarJ0.n0(i12);
                        long jN5 = cVarJ0.n0(i13);
                        int i16 = iF15;
                        long jN6 = cVarJ0.n0(i16);
                        iF15 = i16;
                        int i17 = iF16;
                        int i18 = iF3;
                        boolean z10 = ((int) cVarJ0.n0(i17)) != 0;
                        int i19 = iF17;
                        int i20 = iF4;
                        M5.A aE = X.e((int) cVarJ0.n0(i19));
                        int i21 = iF18;
                        int iN1 = (int) cVarJ0.n0(i21);
                        int i22 = iF19;
                        int iN2 = (int) cVarJ0.n0(i22);
                        int i23 = iF20;
                        long jN7 = cVarJ0.n0(i23);
                        int i24 = iF21;
                        int iN3 = (int) cVarJ0.n0(i24);
                        iF21 = i24;
                        iF22 = iF22;
                        int iN4 = (int) cVarJ0.n0(iF22);
                        int i25 = iF23;
                        Boolean boolValueOf = null;
                        String strY3 = cVarJ0.N(i25) ? null : cVarJ0.y0(i25);
                        int i26 = iF24;
                        Integer numValueOf = cVarJ0.N(i26) ? null : Integer.valueOf((int) cVarJ0.n0(i26));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        Boolean bool = boolValueOf;
                        int i27 = iF25;
                        M5.s sVarD = X.d((int) cVarJ0.n0(i27));
                        int i28 = iF26;
                        androidx.work.impl.utils.h hVarJ = X.j(cVarJ0.i0(i28));
                        int i29 = iF27;
                        boolean z11 = ((int) cVarJ0.n0(i29)) != 0;
                        int i30 = iF28;
                        boolean z12 = ((int) cVarJ0.n0(i30)) != 0;
                        int i31 = iF29;
                        boolean z13 = ((int) cVarJ0.n0(i31)) != 0;
                        iF29 = i31;
                        int i32 = iF30;
                        int i33 = iF31;
                        int i34 = iF32;
                        iF31 = i33;
                        int i35 = iF33;
                        arrayList.add(new z(strY0, bVarF, strY1, strY2, bVarA, bVarA2, jN0, jN1, jN2, new C1645e(hVarJ, sVarD, z11, z12, z13, ((int) cVarJ0.n0(i32)) != 0, cVarJ0.n0(i33), cVarJ0.n0(i34), X.a(cVarJ0.i0(i35))), iN0, enumC1641aC, jN3, jN4, jN5, jN6, z10, aE, iN1, iN2, jN7, iN3, iN4, strY3, bool));
                        iF28 = i30;
                        iF4 = i20;
                        iF17 = i19;
                        iF18 = i21;
                        iF19 = i22;
                        iF20 = i23;
                        iF23 = i25;
                        iF24 = i26;
                        iF25 = i27;
                        iF26 = i28;
                        iF27 = i29;
                        iF33 = i35;
                        iF32 = i34;
                        iF30 = i32;
                        iF = i14;
                        iF3 = i18;
                        iF13 = i12;
                        iF14 = i13;
                        iF2 = i15;
                        iF16 = i17;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // U5.A
    public final void setStopReason(String id2, int i10) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22115a, false, true, new P(i10, id2));
    }

    @Override // U5.A
    public final void t(final long j10, final String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22115a, false, true, new p308oi.l() { // from class: U5.K
            @Override // p308oi.l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                String str = id2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    cVarJ0.y(1, j11);
                    cVarJ0.J(2, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            }
        });
    }

    @Override // U5.A
    public final void u(String id2, androidx.work.b output) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(output, "output");
        p423ue.a.j(this.f22115a, false, true, new C1052k(output, 1, id2));
    }

    @Override // U5.A
    public final void v(z zVar) {
        p423ue.a.j(this.f22115a, false, true, new L(this, 0, zVar));
    }

    @Override // U5.A
    public final List<z> w() {
        return (List) p423ue.a.j(this.f22115a, true, false, new Cc.a(5));
    }

    @Override // U5.A
    public final void x(z zVar) {
        p423ue.a.j(this.f22115a, false, true, new J(this, 0, zVar));
    }

    @Override // U5.A
    public final List<z> y() {
        return (List) p423ue.a.j(this.f22115a, true, false, new a1(4));
    }

    @Override // U5.A
    public final int z(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Number) p423ue.a.j(this.f22115a, false, true, new d6(id2, 1))).intValue();
    }
}
