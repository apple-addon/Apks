package p424U5;

import ai.C8537n;
import androidx.room.AbstractC9486e;
import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import androidx.room.C9466I;
import androidx.room.C9468K;
import androidx.room.C9491j;
import androidx.room.C9495n;
import androidx.room.C9496o;
import androidx.work.C9553b;
import androidx.work.impl.utils.C9564h;
import bi.C10075n;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0332r;
import p039Bh.C0404b;
import p040Bi.C0414e;
import p056Cc.C0620a;
import p066D0.C0744n;
import p067D1.C0747b;
import p067D1.C0753h;
import p089E1.C0951K;
import p089E1.C0976k;
import p108F.AbstractC1207e;
import p108F.C1199a;
import p133G3.C1491f;
import p170I.C2094a1;
import p170I.C2106e1;
import p170I.C2109f1;
import p170I.C2112g1;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p258M5.EnumC3640s;
import p293O.C4189X0;
import p293O.C4271z1;
import p334Pj.EnumC4675a;
import p355Qj.C4841O;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p361R4.C5012i;
import p361R4.C5014k;
import p376Rj.C5497l;
import p377S.C5552P0;
import p389Sb.C6034d6;
import p625ei.C18311f;
import p634f5.C18397f;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6634S implements InterfaceC6617A {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22398a;

    /* JADX INFO: renamed from: b */
    public final a f22399b = new a();

    /* JADX INFO: renamed from: c */
    public final b f22400c = new b();

    /* JADX INFO: renamed from: U5.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6665z> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6665z c6665z) {
            int i10;
            C6665z entity = c6665z;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            int i11 = 1;
            statement.mo13840J(1, entity.f22452a);
            statement.mo13848y(2, C6639X.m9004i(entity.f22453b));
            statement.mo13840J(3, entity.f22454c);
            statement.mo13840J(4, entity.f22455d);
            C9553b c9553b = C9553b.f34583b;
            statement.mo13837A(5, C9553b.b.m13932c(entity.f22456e));
            statement.mo13837A(6, C9553b.b.m13932c(entity.f22457f));
            statement.mo13848y(7, entity.f22458g);
            statement.mo13848y(8, entity.f22459h);
            statement.mo13848y(9, entity.f22460i);
            statement.mo13848y(10, entity.f22462k);
            EnumC3622a backoffPolicy = entity.f22463l;
            C19981l.m26525g(backoffPolicy, "backoffPolicy");
            int i12 = C6639X.a.f22408b[backoffPolicy.ordinal()];
            if (i12 == 1) {
                i10 = 0;
            } else {
                if (i12 != 2) {
                    throw new C8537n();
                }
                i10 = 1;
            }
            statement.mo13848y(11, i10);
            statement.mo13848y(12, entity.f22464m);
            statement.mo13848y(13, entity.f22465n);
            statement.mo13848y(14, entity.f22466o);
            statement.mo13848y(15, entity.f22467p);
            statement.mo13848y(16, entity.f22468q ? 1L : 0L);
            EnumC3613A policy = entity.f22469r;
            C19981l.m26525g(policy, "policy");
            int i13 = C6639X.a.f22410d[policy.ordinal()];
            if (i13 == 1) {
                i11 = 0;
            } else if (i13 != 2) {
                throw new C8537n();
            }
            statement.mo13848y(17, i11);
            statement.mo13848y(18, entity.f22470s);
            statement.mo13848y(19, entity.f22471t);
            statement.mo13848y(20, entity.f22472u);
            statement.mo13848y(21, entity.f22473v);
            statement.mo13848y(22, entity.f22474w);
            String str = entity.f22475x;
            if (str == null) {
                statement.mo13838B(23);
            } else {
                statement.mo13840J(23, str);
            }
            Boolean bool = entity.f22476y;
            Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.mo13838B(24);
            } else {
                statement.mo13848y(24, numValueOf.intValue());
            }
            C3626e c3626e = entity.f22461j;
            statement.mo13848y(25, C6639X.m9002g(c3626e.f12407a));
            statement.mo13837A(26, C6639X.m8997b(c3626e.f12408b));
            statement.mo13848y(27, c3626e.f12409c ? 1L : 0L);
            statement.mo13848y(28, c3626e.f12410d ? 1L : 0L);
            statement.mo13848y(29, c3626e.f12411e ? 1L : 0L);
            statement.mo13848y(30, c3626e.f12412f ? 1L : 0L);
            statement.mo13848y(31, c3626e.f12413g);
            statement.mo13848y(32, c3626e.f12414h);
            statement.mo13837A(33, C6639X.m9003h(c3626e.f12415i));
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* JADX INFO: renamed from: U5.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9486e<C6665z> {
        @Override // androidx.room.AbstractC9486e
        public final void bind(InterfaceC21052c statement, C6665z c6665z) {
            int i10;
            C6665z entity = c6665z;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            int i11 = 1;
            String str = entity.f22452a;
            statement.mo13840J(1, str);
            statement.mo13848y(2, C6639X.m9004i(entity.f22453b));
            statement.mo13840J(3, entity.f22454c);
            statement.mo13840J(4, entity.f22455d);
            C9553b c9553b = C9553b.f34583b;
            statement.mo13837A(5, C9553b.b.m13932c(entity.f22456e));
            statement.mo13837A(6, C9553b.b.m13932c(entity.f22457f));
            statement.mo13848y(7, entity.f22458g);
            statement.mo13848y(8, entity.f22459h);
            statement.mo13848y(9, entity.f22460i);
            statement.mo13848y(10, entity.f22462k);
            EnumC3622a backoffPolicy = entity.f22463l;
            C19981l.m26525g(backoffPolicy, "backoffPolicy");
            int i12 = C6639X.a.f22408b[backoffPolicy.ordinal()];
            if (i12 == 1) {
                i10 = 0;
            } else {
                if (i12 != 2) {
                    throw new C8537n();
                }
                i10 = 1;
            }
            statement.mo13848y(11, i10);
            statement.mo13848y(12, entity.f22464m);
            statement.mo13848y(13, entity.f22465n);
            statement.mo13848y(14, entity.f22466o);
            statement.mo13848y(15, entity.f22467p);
            statement.mo13848y(16, entity.f22468q ? 1L : 0L);
            EnumC3613A policy = entity.f22469r;
            C19981l.m26525g(policy, "policy");
            int i13 = C6639X.a.f22410d[policy.ordinal()];
            if (i13 == 1) {
                i11 = 0;
            } else if (i13 != 2) {
                throw new C8537n();
            }
            statement.mo13848y(17, i11);
            statement.mo13848y(18, entity.f22470s);
            statement.mo13848y(19, entity.f22471t);
            statement.mo13848y(20, entity.f22472u);
            statement.mo13848y(21, entity.f22473v);
            statement.mo13848y(22, entity.f22474w);
            String str2 = entity.f22475x;
            if (str2 == null) {
                statement.mo13838B(23);
            } else {
                statement.mo13840J(23, str2);
            }
            Boolean bool = entity.f22476y;
            Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.mo13838B(24);
            } else {
                statement.mo13848y(24, numValueOf.intValue());
            }
            C3626e c3626e = entity.f22461j;
            statement.mo13848y(25, C6639X.m9002g(c3626e.f12407a));
            statement.mo13837A(26, C6639X.m8997b(c3626e.f12408b));
            statement.mo13848y(27, c3626e.f12409c ? 1L : 0L);
            statement.mo13848y(28, c3626e.f12410d ? 1L : 0L);
            statement.mo13848y(29, c3626e.f12411e ? 1L : 0L);
            statement.mo13848y(30, c3626e.f12412f ? 1L : 0L);
            statement.mo13848y(31, c3626e.f12413g);
            statement.mo13848y(32, c3626e.f12414h);
            statement.mo13837A(33, C6639X.m9003h(c3626e.f12415i));
            statement.mo13840J(34, str);
        }

        @Override // androidx.room.AbstractC9486e
        public final String createQuery() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    public C6634S(AbstractC9504w abstractC9504w) {
        this.f22398a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: A */
    public final int mo8962A(String id2) {
        C19981l.m26525g(id2, "id");
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new C5012i(id2, 3))).intValue();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: B */
    public final int mo8963B() {
        return ((Number) C23512a.m29830j(this.f22398a, true, false, new C0951K(4))).intValue();
    }

    /* JADX INFO: renamed from: C */
    public final void m8990C(InterfaceC21050a interfaceC21050a, C1199a<String, List<C9553b>> c1199a) {
        C1199a.c cVar = (C1199a.c) c1199a.keySet();
        C1199a c1199a2 = C1199a.this;
        if (c1199a2.isEmpty()) {
            return;
        }
        if (c1199a.f3600c > 999) {
            C0404b.m725f(c1199a, new C4271z1(this, 2, interfaceC21050a));
            return;
        }
        StringBuilder sbM2562c = C1491f.m2562c("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        C0747b.m1360c(c1199a2.f3600c, sbM2562c);
        sbM2562c.append(")");
        String string = sbM2562c.toString();
        C19981l.m26524f(string, "toString(...)");
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0(string);
        Iterator it = cVar.iterator();
        int i10 = 1;
        while (true) {
            AbstractC1207e abstractC1207e = (AbstractC1207e) it;
            if (!abstractC1207e.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            }
            interfaceC21052cMo24558J0.mo13840J(i10, (String) abstractC1207e.next());
            i10++;
        }
        int iM736e = C0414e.m736e(interfaceC21052cMo24558J0, "work_spec_id");
        if (iM736e == -1) {
            interfaceC21052cMo24558J0.close();
            return;
        }
        while (interfaceC21052cMo24558J0.mo13839H0()) {
            List<C9553b> list = c1199a.get(interfaceC21052cMo24558J0.mo13849y0(iM736e));
            if (list != null) {
                byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(0);
                C9553b c9553b = C9553b.f34583b;
                list.add(C9553b.b.m13930a(bArrMo13844i0));
            }
        }
        interfaceC21052cMo24558J0.close();
    }

    /* JADX INFO: renamed from: D */
    public final void m8991D(InterfaceC21050a interfaceC21050a, C1199a<String, List<String>> c1199a) {
        C1199a.c cVar = (C1199a.c) c1199a.keySet();
        C1199a c1199a2 = C1199a.this;
        if (c1199a2.isEmpty()) {
            return;
        }
        if (c1199a.f3600c > 999) {
            C0404b.m725f(c1199a, new C5552P0(this, 2, interfaceC21050a));
            return;
        }
        StringBuilder sbM2562c = C1491f.m2562c("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        C0747b.m1360c(c1199a2.f3600c, sbM2562c);
        sbM2562c.append(")");
        String string = sbM2562c.toString();
        C19981l.m26524f(string, "toString(...)");
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0(string);
        Iterator it = cVar.iterator();
        int i10 = 1;
        while (true) {
            AbstractC1207e abstractC1207e = (AbstractC1207e) it;
            if (!abstractC1207e.hasNext()) {
                try {
                    break;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            }
            interfaceC21052cMo24558J0.mo13840J(i10, (String) abstractC1207e.next());
            i10++;
        }
        int iM736e = C0414e.m736e(interfaceC21052cMo24558J0, "work_spec_id");
        if (iM736e == -1) {
            interfaceC21052cMo24558J0.close();
            return;
        }
        while (interfaceC21052cMo24558J0.mo13839H0()) {
            List<String> list = c1199a.get(interfaceC21052cMo24558J0.mo13849y0(iM736e));
            if (list != null) {
                list.add(interfaceC21052cMo24558J0.mo13849y0(0));
            }
        }
        interfaceC21052cMo24558J0.close();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: a */
    public final void mo8964a(String id2) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22398a, false, true, new C5014k(id2, 1));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: b */
    public final void mo8965b(String id2) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22398a, false, true, new C6629M(id2, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: c */
    public final int mo8966c(final long j10, final String id2) {
        C19981l.m26525g(id2, "id");
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new InterfaceC21233l() { // from class: U5.F
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                String str = id2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, j11);
                    interfaceC21052cMo24558J0.mo13840J(2, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        })).intValue();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: d */
    public final List<C6665z> mo8967d(final long j10) {
        return (List) C23512a.m29830j(this.f22398a, true, false, new InterfaceC21233l() { // from class: U5.C
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, j11);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "state");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "worker_class_name");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "input_merger_class_name");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "input");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "output");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "initial_delay");
                    int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, "interval_duration");
                    int iM737f9 = C0414e.m737f(interfaceC21052cMo24558J0, "flex_duration");
                    int iM737f10 = C0414e.m737f(interfaceC21052cMo24558J0, "run_attempt_count");
                    int iM737f11 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_policy");
                    int iM737f12 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_delay_duration");
                    int iM737f13 = C0414e.m737f(interfaceC21052cMo24558J0, "last_enqueue_time");
                    int iM737f14 = C0414e.m737f(interfaceC21052cMo24558J0, "minimum_retention_duration");
                    int iM737f15 = C0414e.m737f(interfaceC21052cMo24558J0, "schedule_requested_at");
                    int iM737f16 = C0414e.m737f(interfaceC21052cMo24558J0, "run_in_foreground");
                    int iM737f17 = C0414e.m737f(interfaceC21052cMo24558J0, "out_of_quota_policy");
                    int iM737f18 = C0414e.m737f(interfaceC21052cMo24558J0, "period_count");
                    int iM737f19 = C0414e.m737f(interfaceC21052cMo24558J0, "generation");
                    int iM737f20 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override");
                    int iM737f21 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override_generation");
                    int iM737f22 = C0414e.m737f(interfaceC21052cMo24558J0, DownloadService.KEY_STOP_REASON);
                    int iM737f23 = C0414e.m737f(interfaceC21052cMo24558J0, "trace_tag");
                    int iM737f24 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_on_system_interruptions");
                    int iM737f25 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_type");
                    int iM737f26 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_request");
                    int iM737f27 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_charging");
                    int iM737f28 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_device_idle");
                    int iM737f29 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_battery_not_low");
                    int iM737f30 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_storage_not_low");
                    int iM737f31 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_content_update_delay");
                    int iM737f32 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_max_content_delay");
                    int iM737f33 = C0414e.m737f(interfaceC21052cMo24558J0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        int i10 = iM737f13;
                        int i11 = iM737f14;
                        C3615C.b bVarM9001f = C6639X.m9001f((int) interfaceC21052cMo24558J0.mo13845n0(iM737f2));
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f3);
                        String strMo13849y2 = interfaceC21052cMo24558J0.mo13849y0(iM737f4);
                        byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(iM737f5);
                        C9553b c9553b = C9553b.f34583b;
                        C9553b c9553bM13930a = C9553b.b.m13930a(bArrMo13844i0);
                        C9553b c9553bM13930a2 = C9553b.b.m13930a(interfaceC21052cMo24558J0.mo13844i0(iM737f6));
                        long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(iM737f7);
                        long jMo13845n1 = interfaceC21052cMo24558J0.mo13845n0(iM737f8);
                        long jMo13845n2 = interfaceC21052cMo24558J0.mo13845n0(iM737f9);
                        int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f10);
                        int i12 = iM737f;
                        int i13 = iM737f2;
                        EnumC3622a enumC3622aM8998c = C6639X.m8998c((int) interfaceC21052cMo24558J0.mo13845n0(iM737f11));
                        long jMo13845n3 = interfaceC21052cMo24558J0.mo13845n0(iM737f12);
                        long jMo13845n4 = interfaceC21052cMo24558J0.mo13845n0(i10);
                        long jMo13845n5 = interfaceC21052cMo24558J0.mo13845n0(i11);
                        int i14 = iM737f15;
                        long jMo13845n6 = interfaceC21052cMo24558J0.mo13845n0(i14);
                        iM737f15 = i14;
                        int i15 = iM737f4;
                        int i16 = iM737f16;
                        int i17 = iM737f3;
                        boolean z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(i16)) != 0;
                        int i18 = iM737f17;
                        int i19 = iM737f5;
                        EnumC3613A enumC3613AM9000e = C6639X.m9000e((int) interfaceC21052cMo24558J0.mo13845n0(i18));
                        int i20 = iM737f18;
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(i20);
                        int i21 = iM737f19;
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(i21);
                        long jMo13845n7 = interfaceC21052cMo24558J0.mo13845n0(iM737f20);
                        int i22 = iM737f21;
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(i22);
                        int i23 = iM737f22;
                        int iMo13845n4 = (int) interfaceC21052cMo24558J0.mo13845n0(i23);
                        int i24 = iM737f23;
                        Boolean boolValueOf = null;
                        String strMo13849y3 = interfaceC21052cMo24558J0.mo13841N(i24) ? null : interfaceC21052cMo24558J0.mo13849y0(i24);
                        int i25 = iM737f24;
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(i25) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(i25));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        iM737f24 = i25;
                        int i26 = iM737f25;
                        Boolean bool = boolValueOf;
                        EnumC3640s enumC3640sM8999d = C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(i26));
                        int i27 = iM737f26;
                        C9564h c9564hM9005j = C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(i27));
                        iM737f25 = i26;
                        int i28 = iM737f27;
                        boolean z11 = ((int) interfaceC21052cMo24558J0.mo13845n0(i28)) != 0;
                        iM737f27 = i28;
                        int i29 = iM737f28;
                        boolean z12 = ((int) interfaceC21052cMo24558J0.mo13845n0(i29)) != 0;
                        iM737f28 = i29;
                        int i30 = iM737f29;
                        boolean z13 = ((int) interfaceC21052cMo24558J0.mo13845n0(i30)) != 0;
                        iM737f29 = i30;
                        int i31 = iM737f30;
                        int i32 = iM737f31;
                        int i33 = iM737f32;
                        iM737f31 = i32;
                        int i34 = iM737f33;
                        arrayList.add(new C6665z(strMo13849y0, bVarM9001f, strMo13849y1, strMo13849y2, c9553bM13930a, c9553bM13930a2, jMo13845n0, jMo13845n1, jMo13845n2, new C3626e(c9564hM9005j, enumC3640sM8999d, z11, z12, z13, ((int) interfaceC21052cMo24558J0.mo13845n0(i31)) != 0, interfaceC21052cMo24558J0.mo13845n0(i32), interfaceC21052cMo24558J0.mo13845n0(i33), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(i34))), iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, jMo13845n5, jMo13845n6, z10, enumC3613AM9000e, iMo13845n1, iMo13845n2, jMo13845n7, iMo13845n3, iMo13845n4, strMo13849y3, bool));
                        iM737f33 = i34;
                        iM737f32 = i33;
                        iM737f30 = i31;
                        iM737f = i12;
                        iM737f3 = i17;
                        iM737f16 = i16;
                        iM737f13 = i10;
                        iM737f2 = i13;
                        iM737f18 = i20;
                        iM737f14 = i11;
                        iM737f5 = i19;
                        iM737f17 = i18;
                        iM737f19 = i21;
                        iM737f21 = i22;
                        iM737f22 = i23;
                        iM737f23 = i24;
                        iM737f26 = i27;
                        iM737f4 = i15;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: e */
    public final void mo8968e(int i10, String id2) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22398a, false, true, new C0332r(i10, 1, id2));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: f */
    public final List<C6665z> mo8969f() {
        return (List) C23512a.m29830j(this.f22398a, true, false, new C6620D(0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: g */
    public final List<String> mo8970g(String name) {
        C19981l.m26525g(name, "name");
        return (List) C23512a.m29830j(this.f22398a, true, false, new C6624H(name, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: h */
    public final C3615C.b mo8971h(String id2) {
        C19981l.m26525g(id2, "id");
        return (C3615C.b) C23512a.m29830j(this.f22398a, true, false, new C6623G(id2, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: i */
    public final C6665z mo8972i(String id2) {
        C19981l.m26525g(id2, "id");
        return (C6665z) C23512a.m29830j(this.f22398a, true, false, new C6618B(id2, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: j */
    public final int mo8973j(String id2) {
        C19981l.m26525g(id2, "id");
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new C6625I(id2, 0))).intValue();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: k */
    public final List<String> mo8974k(String str) {
        return (List) C23512a.m29830j(this.f22398a, true, false, new C6630N(str, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: l */
    public final List<C9553b> mo8975l(String id2) {
        C19981l.m26525g(id2, "id");
        return (List) C23512a.m29830j(this.f22398a, true, false, new C6631O(id2, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: m */
    public final List<C6665z.c> mo8976m(String name) {
        C19981l.m26525g(name, "name");
        return (List) C23512a.m29830j(this.f22398a, true, true, new C4189X0(name, 2, this));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: n */
    public final int mo8977n() {
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new C2112g1(5))).intValue();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: o */
    public final int mo8978o(C3615C.b state, String id2) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(id2, "id");
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new C0753h(state, 2, id2))).intValue();
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: p */
    public final List mo8979p() {
        return (List) C23512a.m29830j(this.f22398a, true, false, new C2109f1(1));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: q */
    public final List<C6665z.b> mo8980q(String name) {
        C19981l.m26525g(name, "name");
        return (List) C23512a.m29830j(this.f22398a, true, false, new C6633Q(name, 0));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: r */
    public final C18397f mo8981r() {
        C2106e1 c2106e1 = new C2106e1(3);
        AbstractC9504w abstractC9504w = this.f22398a;
        C9491j invalidationTracker = abstractC9504w.getInvalidationTracker();
        String[] tables = (String[]) Arrays.copyOf(new String[]{"workspec"}, 1);
        invalidationTracker.getClass();
        C19981l.m26525g(tables, "tables");
        C9466I c9466i = invalidationTracker.f34268c;
        Pair<String[], int[]> pairM13822g = c9466i.m13822g(tables);
        String[] resolvedTableNames = pairM13822g.component1();
        int[] tableIds = pairM13822g.component2();
        C19981l.m26525g(resolvedTableNames, "resolvedTableNames");
        C19981l.m26525g(tableIds, "tableIds");
        InterfaceC4864g c4877m0 = new C4877m0(new C9468K(c9466i, tableIds, resolvedTableNames, null));
        C9496o c9496o = invalidationTracker.f34274i;
        C9495n c9495n = c9496o != null ? new C9495n(c9496o.f34297h, resolvedTableNames) : null;
        if (c9495n != null) {
            int i10 = C4841O.f16209a;
            c4877m0 = new C5497l(C10075n.m14351K(new InterfaceC4864g[]{c4877m0, c9495n}), C18311f.f58862a, -2, EnumC4675a.SUSPEND);
        }
        return new C18397f(C12947Q0.m16677g(c4877m0, -1), abstractC9504w, c2106e1);
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: s */
    public final List<C6665z> mo8982s(final int i10) {
        return (List) C23512a.m29830j(this.f22398a, true, false, new InterfaceC21233l() { // from class: U5.E
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                int i11 = i10;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, i11);
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "state");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "worker_class_name");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "input_merger_class_name");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "input");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "output");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "initial_delay");
                    int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, "interval_duration");
                    int iM737f9 = C0414e.m737f(interfaceC21052cMo24558J0, "flex_duration");
                    int iM737f10 = C0414e.m737f(interfaceC21052cMo24558J0, "run_attempt_count");
                    int iM737f11 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_policy");
                    int iM737f12 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_delay_duration");
                    int iM737f13 = C0414e.m737f(interfaceC21052cMo24558J0, "last_enqueue_time");
                    int iM737f14 = C0414e.m737f(interfaceC21052cMo24558J0, "minimum_retention_duration");
                    int iM737f15 = C0414e.m737f(interfaceC21052cMo24558J0, "schedule_requested_at");
                    int iM737f16 = C0414e.m737f(interfaceC21052cMo24558J0, "run_in_foreground");
                    int iM737f17 = C0414e.m737f(interfaceC21052cMo24558J0, "out_of_quota_policy");
                    int iM737f18 = C0414e.m737f(interfaceC21052cMo24558J0, "period_count");
                    int iM737f19 = C0414e.m737f(interfaceC21052cMo24558J0, "generation");
                    int iM737f20 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override");
                    int iM737f21 = C0414e.m737f(interfaceC21052cMo24558J0, "next_schedule_time_override_generation");
                    int iM737f22 = C0414e.m737f(interfaceC21052cMo24558J0, DownloadService.KEY_STOP_REASON);
                    int iM737f23 = C0414e.m737f(interfaceC21052cMo24558J0, "trace_tag");
                    int iM737f24 = C0414e.m737f(interfaceC21052cMo24558J0, "backoff_on_system_interruptions");
                    int iM737f25 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_type");
                    int iM737f26 = C0414e.m737f(interfaceC21052cMo24558J0, "required_network_request");
                    int iM737f27 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_charging");
                    int iM737f28 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_device_idle");
                    int iM737f29 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_battery_not_low");
                    int iM737f30 = C0414e.m737f(interfaceC21052cMo24558J0, "requires_storage_not_low");
                    int iM737f31 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_content_update_delay");
                    int iM737f32 = C0414e.m737f(interfaceC21052cMo24558J0, "trigger_max_content_delay");
                    int iM737f33 = C0414e.m737f(interfaceC21052cMo24558J0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        int i12 = iM737f13;
                        int i13 = iM737f14;
                        C3615C.b bVarM9001f = C6639X.m9001f((int) interfaceC21052cMo24558J0.mo13845n0(iM737f2));
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f3);
                        String strMo13849y2 = interfaceC21052cMo24558J0.mo13849y0(iM737f4);
                        byte[] bArrMo13844i0 = interfaceC21052cMo24558J0.mo13844i0(iM737f5);
                        C9553b c9553b = C9553b.f34583b;
                        C9553b c9553bM13930a = C9553b.b.m13930a(bArrMo13844i0);
                        C9553b c9553bM13930a2 = C9553b.b.m13930a(interfaceC21052cMo24558J0.mo13844i0(iM737f6));
                        long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(iM737f7);
                        long jMo13845n1 = interfaceC21052cMo24558J0.mo13845n0(iM737f8);
                        long jMo13845n2 = interfaceC21052cMo24558J0.mo13845n0(iM737f9);
                        int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f10);
                        int i14 = iM737f;
                        int i15 = iM737f2;
                        EnumC3622a enumC3622aM8998c = C6639X.m8998c((int) interfaceC21052cMo24558J0.mo13845n0(iM737f11));
                        long jMo13845n3 = interfaceC21052cMo24558J0.mo13845n0(iM737f12);
                        long jMo13845n4 = interfaceC21052cMo24558J0.mo13845n0(i12);
                        long jMo13845n5 = interfaceC21052cMo24558J0.mo13845n0(i13);
                        int i16 = iM737f15;
                        long jMo13845n6 = interfaceC21052cMo24558J0.mo13845n0(i16);
                        iM737f15 = i16;
                        int i17 = iM737f16;
                        int i18 = iM737f3;
                        boolean z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(i17)) != 0;
                        int i19 = iM737f17;
                        int i20 = iM737f4;
                        EnumC3613A enumC3613AM9000e = C6639X.m9000e((int) interfaceC21052cMo24558J0.mo13845n0(i19));
                        int i21 = iM737f18;
                        int iMo13845n1 = (int) interfaceC21052cMo24558J0.mo13845n0(i21);
                        int i22 = iM737f19;
                        int iMo13845n2 = (int) interfaceC21052cMo24558J0.mo13845n0(i22);
                        int i23 = iM737f20;
                        long jMo13845n7 = interfaceC21052cMo24558J0.mo13845n0(i23);
                        int i24 = iM737f21;
                        int iMo13845n3 = (int) interfaceC21052cMo24558J0.mo13845n0(i24);
                        iM737f21 = i24;
                        iM737f22 = iM737f22;
                        int iMo13845n4 = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f22);
                        int i25 = iM737f23;
                        Boolean boolValueOf = null;
                        String strMo13849y3 = interfaceC21052cMo24558J0.mo13841N(i25) ? null : interfaceC21052cMo24558J0.mo13849y0(i25);
                        int i26 = iM737f24;
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(i26) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(i26));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        Boolean bool = boolValueOf;
                        int i27 = iM737f25;
                        EnumC3640s enumC3640sM8999d = C6639X.m8999d((int) interfaceC21052cMo24558J0.mo13845n0(i27));
                        int i28 = iM737f26;
                        C9564h c9564hM9005j = C6639X.m9005j(interfaceC21052cMo24558J0.mo13844i0(i28));
                        int i29 = iM737f27;
                        boolean z11 = ((int) interfaceC21052cMo24558J0.mo13845n0(i29)) != 0;
                        int i30 = iM737f28;
                        boolean z12 = ((int) interfaceC21052cMo24558J0.mo13845n0(i30)) != 0;
                        int i31 = iM737f29;
                        boolean z13 = ((int) interfaceC21052cMo24558J0.mo13845n0(i31)) != 0;
                        iM737f29 = i31;
                        int i32 = iM737f30;
                        int i33 = iM737f31;
                        int i34 = iM737f32;
                        iM737f31 = i33;
                        int i35 = iM737f33;
                        arrayList.add(new C6665z(strMo13849y0, bVarM9001f, strMo13849y1, strMo13849y2, c9553bM13930a, c9553bM13930a2, jMo13845n0, jMo13845n1, jMo13845n2, new C3626e(c9564hM9005j, enumC3640sM8999d, z11, z12, z13, ((int) interfaceC21052cMo24558J0.mo13845n0(i32)) != 0, interfaceC21052cMo24558J0.mo13845n0(i33), interfaceC21052cMo24558J0.mo13845n0(i34), C6639X.m8996a(interfaceC21052cMo24558J0.mo13844i0(i35))), iMo13845n0, enumC3622aM8998c, jMo13845n3, jMo13845n4, jMo13845n5, jMo13845n6, z10, enumC3613AM9000e, iMo13845n1, iMo13845n2, jMo13845n7, iMo13845n3, iMo13845n4, strMo13849y3, bool));
                        iM737f28 = i30;
                        iM737f4 = i20;
                        iM737f17 = i19;
                        iM737f18 = i21;
                        iM737f19 = i22;
                        iM737f20 = i23;
                        iM737f23 = i25;
                        iM737f24 = i26;
                        iM737f25 = i27;
                        iM737f26 = i28;
                        iM737f27 = i29;
                        iM737f33 = i35;
                        iM737f32 = i34;
                        iM737f30 = i32;
                        iM737f = i14;
                        iM737f3 = i18;
                        iM737f13 = i12;
                        iM737f14 = i13;
                        iM737f2 = i15;
                        iM737f16 = i17;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p424U5.InterfaceC6617A
    public final void setStopReason(String id2, int i10) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22398a, false, true, new C6632P(i10, id2));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: t */
    public final void mo8983t(final long j10, final String id2) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22398a, false, true, new InterfaceC21233l() { // from class: U5.K
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) throws Exception {
                long j11 = j10;
                String str = id2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, j11);
                    interfaceC21052cMo24558J0.mo13840J(2, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            }
        });
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: u */
    public final void mo8984u(String id2, C9553b output) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(output, "output");
        C23512a.m29830j(this.f22398a, false, true, new C0976k(output, 1, id2));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: v */
    public final void mo8985v(C6665z c6665z) {
        C23512a.m29830j(this.f22398a, false, true, new C6628L(this, 0, c6665z));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: w */
    public final List<C6665z> mo8986w() {
        return (List) C23512a.m29830j(this.f22398a, true, false, new C0620a(5));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: x */
    public final void mo8987x(C6665z c6665z) {
        C23512a.m29830j(this.f22398a, false, true, new C6626J(this, 0, c6665z));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: y */
    public final List<C6665z> mo8988y() {
        return (List) C23512a.m29830j(this.f22398a, true, false, new C2094a1(4));
    }

    @Override // p424U5.InterfaceC6617A
    /* JADX INFO: renamed from: z */
    public final int mo8989z(String id2) {
        C19981l.m26525g(id2, "id");
        return ((Number) C23512a.m29830j(this.f22398a, false, true, new C6034d6(id2, 1))).intValue();
    }
}
