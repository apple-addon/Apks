package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p025B3.C0236h;
import p118F9.C1357c;
import p899ue.C23512a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17159g implements InterfaceC17194l, InterfaceC17229q, Iterable<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public final TreeMap f55191a;

    /* JADX INFO: renamed from: b */
    public final TreeMap f55192b;

    public C17159g() {
        this.f55191a = new TreeMap();
        this.f55192b = new TreeMap();
    }

    /* JADX INFO: renamed from: A */
    public final int m21447A() {
        TreeMap treeMap = this.f55191a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    /* JADX INFO: renamed from: B */
    public final String m21448B(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (!this.f55191a.isEmpty()) {
            for (int i10 = 0; i10 < m21447A(); i10++) {
                InterfaceC17229q interfaceC17229qM21463u = m21463u(i10);
                sb2.append(str);
                if (!(interfaceC17229qM21463u instanceof C17278x) && !(interfaceC17229qM21463u instanceof C17215o)) {
                    sb2.append(interfaceC17229qM21463u.mo21456e());
                }
            }
            sb2.delete(0, str.length());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: D */
    public final void m21449D(int i10) {
        TreeMap treeMap = this.f55191a;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i10 > iIntValue || i10 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i10));
        if (i10 == iIntValue) {
            int i11 = i10 - 1;
            if (treeMap.containsKey(Integer.valueOf(i11)) || i11 < 0) {
                return;
            }
            treeMap.put(Integer.valueOf(i11), InterfaceC17229q.f55292v);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            InterfaceC17229q interfaceC17229q = (InterfaceC17229q) treeMap.get(Integer.valueOf(i10));
            if (interfaceC17229q != null) {
                treeMap.put(Integer.valueOf(i10 - 1), interfaceC17229q);
                treeMap.remove(Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m21450E(int i10, InterfaceC17229q interfaceC17229q) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C1357c.m2282a(i10, "Out of bounds index: "));
        }
        TreeMap treeMap = this.f55191a;
        if (interfaceC17229q == null) {
            treeMap.remove(Integer.valueOf(i10));
        } else {
            treeMap.put(Integer.valueOf(i10), interfaceC17229q);
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m21451F(int i10) {
        if (i10 >= 0) {
            TreeMap treeMap = this.f55191a;
            if (i10 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i10));
            }
        }
        throw new IndexOutOfBoundsException(C1357c.m2282a(i10, "Out of bounds index: "));
    }

    /* JADX INFO: renamed from: H */
    public final Iterator<Integer> m21452H() {
        return this.f55191a.keySet().iterator();
    }

    /* JADX INFO: renamed from: I */
    public final ArrayList m21453I() {
        ArrayList arrayList = new ArrayList(m21447A());
        for (int i10 = 0; i10 < m21447A(); i10++) {
            arrayList.add(m21463u(i10));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        C17159g c17159g = new C17159g();
        for (Map.Entry entry : this.f55191a.entrySet()) {
            boolean z10 = entry.getValue() instanceof InterfaceC17194l;
            TreeMap treeMap = c17159g.f55191a;
            if (z10) {
                treeMap.put((Integer) entry.getKey(), (InterfaceC17229q) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((InterfaceC17229q) entry.getValue()).mo21454c());
            }
        }
        return c17159g;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        TreeMap treeMap = this.f55191a;
        if (treeMap.size() == 1) {
            return m21463u(0).mo21455d();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        return m21448B(",");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C17159g)) {
            return false;
        }
        C17159g c17159g = (C17159g) obj;
        if (m21447A() != c17159g.m21447A()) {
            return false;
        }
        TreeMap treeMap = this.f55191a;
        if (treeMap.isEmpty()) {
            return c17159g.f55191a.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!m21463u(iIntValue).equals(c17159g.m21463u(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return new C17151f(this.f55191a.keySet().iterator(), this.f55192b.keySet().iterator());
    }

    public final int hashCode() {
        return this.f55191a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC17229q> iterator() {
        return new C17173i(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: n */
    public final InterfaceC17229q mo21459n(String str) {
        InterfaceC17229q interfaceC17229q;
        if ("length".equals(str)) {
            return new C17180j(Double.valueOf(m21447A()));
        }
        return (!mo21460q(str) || (interfaceC17229q = (InterfaceC17229q) this.f55192b.get(str)) == null) ? InterfaceC17229q.f55292v : interfaceC17229q;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: q */
    public final boolean mo21460q(String str) {
        return "length".equals(str) || this.f55192b.containsKey(str);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0179  */
    /* JADX WARN: Code duplicated, block: B:101:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0187  */
    /* JADX WARN: Code duplicated, block: B:105:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0192  */
    /* JADX WARN: Code duplicated, block: B:109:0x0195  */
    /* JADX WARN: Code duplicated, block: B:111:0x019d  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c2 A[PHI: r6 r31
      0x01c2: PHI (r6v6 java.lang.String) = (r6v5 java.lang.String), (r6v9 java.lang.String) binds: [B:119:0x01c0, B:115:0x01b1] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r31v6 double) = (r31v5 double), (r31v9 double) binds: [B:119:0x01c0, B:115:0x01b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e8 A[PHI: r3 r6 r31
      0x01e8: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v8 java.lang.String) binds: [B:128:0x01e6, B:124:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v4 java.lang.String) binds: [B:128:0x01e6, B:124:0x01d3] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r31v3 double) = (r31v2 double), (r31v4 double) binds: [B:128:0x01e6, B:124:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:135:0x0202  */
    /* JADX WARN: Code duplicated, block: B:137:0x0206  */
    /* JADX WARN: Code duplicated, block: B:139:0x020e  */
    /* JADX WARN: Code duplicated, block: B:141:0x021a  */
    /* JADX WARN: Code duplicated, block: B:143:0x022c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0236  */
    /* JADX WARN: Code duplicated, block: B:148:0x0257  */
    /* JADX WARN: Code duplicated, block: B:150:0x025f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0265  */
    /* JADX WARN: Code duplicated, block: B:153:0x026c  */
    /* JADX WARN: Code duplicated, block: B:157:0x027a  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02af  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:172:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:174:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:176:0x02da  */
    /* JADX WARN: Code duplicated, block: B:178:0x02df  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:184:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:186:0x031e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0326  */
    /* JADX WARN: Code duplicated, block: B:190:0x0331  */
    /* JADX WARN: Code duplicated, block: B:192:0x0350  */
    /* JADX WARN: Code duplicated, block: B:193:0x0356  */
    /* JADX WARN: Code duplicated, block: B:197:0x0365 A[LOOP:2: B:195:0x0360->B:197:0x0365, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0370  */
    /* JADX WARN: Code duplicated, block: B:202:0x037e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0386  */
    /* JADX WARN: Code duplicated, block: B:206:0x039f  */
    /* JADX WARN: Code duplicated, block: B:208:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:211:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:213:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:215:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:217:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:220:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:226:0x0410 A[LOOP:3: B:224:0x040a->B:226:0x0410, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x041f  */
    /* JADX WARN: Code duplicated, block: B:230:0x043a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0440  */
    /* JADX WARN: Code duplicated, block: B:235:0x044c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0491  */
    /* JADX WARN: Code duplicated, block: B:245:0x0497  */
    /* JADX WARN: Code duplicated, block: B:247:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:250:0x04ab A[LOOP:5: B:248:0x04a5->B:250:0x04ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:257:0x04db  */
    /* JADX WARN: Code duplicated, block: B:259:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:265:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:269:0x050b  */
    /* JADX WARN: Code duplicated, block: B:272:0x0519  */
    /* JADX WARN: Code duplicated, block: B:274:0x0523  */
    /* JADX WARN: Code duplicated, block: B:276:0x053e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0544  */
    /* JADX WARN: Code duplicated, block: B:280:0x054a  */
    /* JADX WARN: Code duplicated, block: B:282:0x0552  */
    /* JADX WARN: Code duplicated, block: B:284:0x0558  */
    /* JADX WARN: Code duplicated, block: B:286:0x0562  */
    /* JADX WARN: Code duplicated, block: B:289:0x0571  */
    /* JADX WARN: Code duplicated, block: B:291:0x0581 A[LOOP:6: B:287:0x056b->B:291:0x0581, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x059b A[LOOP:7: B:295:0x0595->B:297:0x059b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:301:0x05bf A[LOOP:8: B:299:0x05b9->B:301:0x05bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:304:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:306:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:309:0x0610  */
    /* JADX WARN: Code duplicated, block: B:311:0x062a  */
    /* JADX WARN: Code duplicated, block: B:313:0x0634  */
    /* JADX WARN: Code duplicated, block: B:316:0x0645  */
    /* JADX WARN: Code duplicated, block: B:317:0x064c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0652  */
    /* JADX WARN: Code duplicated, block: B:322:0x0658  */
    /* JADX WARN: Code duplicated, block: B:324:0x0664  */
    /* JADX WARN: Code duplicated, block: B:333:0x0688  */
    /* JADX WARN: Code duplicated, block: B:335:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:338:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:340:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:342:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:344:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:346:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:348:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:349:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:351:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:354:0x0709  */
    /* JADX WARN: Code duplicated, block: B:356:0x0729  */
    /* JADX WARN: Code duplicated, block: B:359:0x0732 A[LOOP:10: B:357:0x072a->B:359:0x0732, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:362:0x0748  */
    /* JADX WARN: Code duplicated, block: B:365:0x074f  */
    /* JADX WARN: Code duplicated, block: B:367:0x075f  */
    /* JADX WARN: Code duplicated, block: B:369:0x0767  */
    /* JADX WARN: Code duplicated, block: B:371:0x076d  */
    /* JADX WARN: Code duplicated, block: B:372:0x0775  */
    /* JADX WARN: Code duplicated, block: B:374:0x0781  */
    /* JADX WARN: Code duplicated, block: B:376:0x0791  */
    /* JADX WARN: Code duplicated, block: B:384:0x07c2 A[ADDED_TO_REGION, LOOP:13: B:384:0x07c2->B:385:0x07c4, LOOP_START, PHI: r0
      0x07c2: PHI (r0v24 int) = (r0v23 int), (r0v25 int) binds: [B:353:0x0707, B:385:0x07c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:385:0x07c4 A[LOOP:13: B:384:0x07c2->B:385:0x07c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:387:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:389:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:391:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:393:0x0800  */
    /* JADX WARN: Code duplicated, block: B:395:0x0806  */
    /* JADX WARN: Code duplicated, block: B:398:0x0824 A[LOOP:14: B:396:0x081e->B:398:0x0824, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:400:0x0837  */
    /* JADX WARN: Code duplicated, block: B:402:0x083d  */
    /* JADX WARN: Code duplicated, block: B:404:0x084d  */
    /* JADX WARN: Code duplicated, block: B:407:0x0857  */
    /* JADX WARN: Code duplicated, block: B:409:0x0867  */
    /* JADX WARN: Code duplicated, block: B:414:0x087b A[LOOP:16: B:412:0x0875->B:414:0x087b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:419:0x089f  */
    /* JADX WARN: Code duplicated, block: B:440:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x07ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x07ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x079d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x0896 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x0892 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x086f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x012b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0146  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:93:0x0167  */
    /* JADX WARN: Code duplicated, block: B:96:0x016e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0171  */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03b7, code lost:
    
        if (p899ue.C23512a.m29833m(r33, r35, (com.google.android.gms.internal.measurement.C17236r) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).m21447A() != m21447A()) goto L241;
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        String str2;
        String str3;
        Object obj;
        Double dValueOf;
        InterfaceC17229q interfaceC17229qM20744a;
        TreeMap treeMap;
        String str4;
        double d10;
        byte b10;
        C17159g c17159g;
        Iterator it;
        InterfaceC17229q interfaceC17229qM20744a2;
        int iM21447A;
        C17159g c17159g2;
        Iterator<Integer> itM21452H;
        InterfaceC17229q interfaceC17229qM20744a3;
        C17159g c17159g3;
        C17159g c17159g4;
        Iterator<Integer> itM21452H2;
        int iM21755a;
        int iM21447A2;
        C17159g c17159g5;
        int iMax;
        int i10;
        InterfaceC17229q interfaceC17229qM20744a4;
        int i11;
        int iIntValue;
        TreeMap treeMap2;
        TreeMap treeMap3;
        InterfaceC17229q interfaceC17229q;
        int i12;
        InterfaceC17229q interfaceC17229qM20744a5;
        double dM21447A;
        double d11;
        int iMin;
        InterfaceC17229q interfaceC17229qM20744a6;
        double dM21755a;
        C17159g c17159g6;
        Iterator it2;
        int iM21447A3;
        Iterator<Integer> itM21452H3;
        Iterator<Integer> itM21452H4;
        InterfaceC17229q interfaceC17229qM20744a7;
        InterfaceC17229q interfaceC17229qM20744a8;
        int iM21447A4;
        String strMo21456e;
        InterfaceC17229q interfaceC17229qM20744a9;
        Iterator it3;
        InterfaceC17229q interfaceC17229qM20744a10;
        Iterator<Integer> itM21452H5;
        int iIntValue2;
        AbstractC17201m abstractC17201m;
        Iterator it4;
        int i13;
        InterfaceC17229q interfaceC17229qM20744a11;
        InterfaceC17229q interfaceC17229qM20744a12;
        double dM21447A2;
        double dM21755a2;
        double dMin;
        C17159g c17159g7;
        int i14;
        double dM21755a3;
        int iM21447A5;
        int i15;
        int i16;
        C17204m2 c17204m3;
        Double d12;
        double dM21755a4;
        Iterator<Integer> itM21452H6;
        double d13;
        String str5 = "toString";
        if (!"concat".equals(str) && !"every".equals(str) && !"filter".equals(str) && !"forEach".equals(str) && !"indexOf".equals(str) && !"join".equals(str) && !"lastIndexOf".equals(str) && !"map".equals(str) && !"pop".equals(str) && !"push".equals(str) && !"reduce".equals(str) && !"reduceRight".equals(str) && !"reverse".equals(str) && !"shift".equals(str) && !"slice".equals(str) && !"some".equals(str)) {
            str2 = "filter";
            str3 = "sort";
            if (!str3.equals(str)) {
                obj = "reduce";
                if (!"splice".equals(str)) {
                    if (str5.equals(str)) {
                        str5 = str5;
                    } else {
                        str5 = str5;
                        if (!"unshift".equals(str)) {
                            return C0236h.m497r(this, new C17243s(str), c17204m2, arrayList);
                        }
                    }
                }
            }
            dValueOf = Double.valueOf(-1.0d);
            interfaceC17229qM20744a = InterfaceC17229q.f55292v;
            treeMap = this.f55191a;
            switch (str.hashCode()) {
                case -1776922004:
                    str2 = str2;
                    str5 = str5;
                    str4 = "forEach";
                    d10 = 0.0d;
                    if (str.equals(str5)) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -1354795244:
                    str2 = str2;
                    str4 = "forEach";
                    d10 = 0.0d;
                    if (str.equals("concat")) {
                        str5 = str5;
                        b10 = 1;
                    } else {
                        b10 = -1;
                        str5 = str5;
                    }
                    break;
                case -1274492040:
                    str2 = str2;
                    str4 = "forEach";
                    d10 = 0.0d;
                    if (str.equals(str2)) {
                        str5 = str5;
                        b10 = 2;
                    } else {
                        b10 = -1;
                        str5 = str5;
                    }
                    break;
                case -934873754:
                    str4 = "forEach";
                    d10 = 0.0d;
                    if (str.equals(obj)) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                    str2 = str2;
                    str5 = str5;
                    break;
                case -895859076:
                    str4 = "forEach";
                    d10 = 0.0d;
                    if (str.equals("splice")) {
                        b10 = 4;
                    } else {
                        b10 = -1;
                    }
                    str2 = str2;
                    str5 = str5;
                    break;
                case -678635926:
                    str4 = "forEach";
                    if (str.equals(str4)) {
                        b10 = 5;
                    } else {
                        b10 = -1;
                    }
                    d10 = 0.0d;
                    break;
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        b10 = 6;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case -277637751:
                    if (str.equals("unshift")) {
                        b10 = 7;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 107868:
                    if (str.equals("map")) {
                        b10 = 8;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 111185:
                    if (str.equals("pop")) {
                        b10 = 9;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 3267882:
                    if (str.equals("join")) {
                        b10 = 10;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 3452698:
                    if (str.equals("push")) {
                        b10 = 11;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 3536116:
                    if (str.equals("some")) {
                        b10 = 12;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 3536286:
                    if (str.equals(str3)) {
                        b10 = 13;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 96891675:
                    if (str.equals("every")) {
                        b10 = 14;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 109407362:
                    if (str.equals("shift")) {
                        b10 = 15;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 109526418:
                    if (str.equals("slice")) {
                        b10 = 16;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 965561430:
                    if (str.equals("reduceRight")) {
                        b10 = 17;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 1099846370:
                    if (str.equals("reverse")) {
                        b10 = 18;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                case 1943291465:
                    if (str.equals("indexOf")) {
                        b10 = 19;
                    } else {
                        b10 = -1;
                    }
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
                default:
                    b10 = -1;
                    str4 = "forEach";
                    d10 = 0.0d;
                    break;
            }
            switch (b10) {
                case 0:
                    C17294z1.m21759e(0, str5, arrayList);
                    return new C17243s(m21448B(","));
                case 1:
                    c17159g = (C17159g) mo21454c();
                    if (!arrayList.isEmpty()) {
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it.next());
                            if (!(interfaceC17229qM20744a2 instanceof C17187k)) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            iM21447A = c17159g.m21447A();
                            if (interfaceC17229qM20744a2 instanceof C17159g) {
                                c17159g2 = (C17159g) interfaceC17229qM20744a2;
                                itM21452H = c17159g2.m21452H();
                                while (itM21452H.hasNext()) {
                                    Integer next = itM21452H.next();
                                    c17159g.m21450E(next.intValue() + iM21447A, c17159g2.m21463u(next.intValue()));
                                }
                            } else {
                                c17159g.m21450E(iM21447A, interfaceC17229qM20744a2);
                            }
                        }
                    }
                    return c17159g;
                case 2:
                    C17294z1.m21759e(1, str2, arrayList);
                    interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a3 instanceof C17236r) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (treeMap.size() == 0) {
                        return new C17159g();
                    }
                    c17159g3 = (C17159g) mo21454c();
                    C17159g c17159gM29833m = C23512a.m29833m(this, c17204m2, (C17236r) interfaceC17229qM20744a3, null, Boolean.TRUE);
                    c17159g4 = new C17159g();
                    itM21452H2 = c17159gM29833m.m21452H();
                    while (itM21452H2.hasNext()) {
                        c17159g4.m21464y(c17159g3.m21463u(itM21452H2.next().intValue()));
                    }
                    return c17159g4;
                case 3:
                    return C23512a.m29834n(this, c17204m2, arrayList, true);
                case 4:
                    if (arrayList.isEmpty()) {
                        return new C17159g();
                    }
                    iM21755a = (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue());
                    if (iM21755a < 0) {
                        iM21755a = Math.max(0, m21447A() + iM21755a);
                    } else if (iM21755a > m21447A()) {
                        iM21755a = m21447A();
                    }
                    iM21447A2 = m21447A();
                    c17159g5 = new C17159g();
                    if (arrayList.size() > 1) {
                        iMax = Math.max(0, (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()));
                        if (iMax > 0) {
                            for (i12 = iM21755a; i12 < Math.min(iM21447A2, iM21755a + iMax); i12++) {
                                c17159g5.m21464y(m21463u(iM21755a));
                                m21449D(iM21755a);
                            }
                        }
                        if (arrayList.size() > 2) {
                            i10 = 2;
                            while (i10 < arrayList.size()) {
                                interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10));
                                if (!(interfaceC17229qM20744a4 instanceof C17187k)) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                i11 = (iM21755a + i10) - 2;
                                if (i11 >= 0) {
                                    throw new IllegalArgumentException(C1357c.m2282a(i11, "Invalid value index: "));
                                }
                                if (i11 >= m21447A()) {
                                    m21450E(i11, interfaceC17229qM20744a4);
                                    treeMap2 = treeMap;
                                } else {
                                    iIntValue = ((Integer) treeMap.lastKey()).intValue();
                                    while (iIntValue >= i11) {
                                        treeMap3 = treeMap;
                                        interfaceC17229q = (InterfaceC17229q) treeMap3.get(Integer.valueOf(iIntValue));
                                        if (interfaceC17229q != null) {
                                            m21450E(iIntValue + 1, interfaceC17229q);
                                            treeMap3.remove(Integer.valueOf(iIntValue));
                                        }
                                        iIntValue--;
                                        treeMap = treeMap3;
                                    }
                                    treeMap2 = treeMap;
                                    m21450E(i11, interfaceC17229qM20744a4);
                                }
                                i10++;
                                treeMap = treeMap2;
                            }
                        }
                    } else {
                        while (iM21755a < iM21447A2) {
                            c17159g5.m21464y(m21463u(iM21755a));
                            m21450E(iM21755a, null);
                            iM21755a++;
                        }
                    }
                    return c17159g5;
                case 5:
                    C17294z1.m21759e(1, str4, arrayList);
                    interfaceC17229qM20744a5 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a5 instanceof C17236r) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (treeMap.size() != 0) {
                        C23512a.m29833m(this, c17204m2, (C17236r) interfaceC17229qM20744a5, null, null);
                        return interfaceC17229qM20744a;
                    }
                    return interfaceC17229qM20744a;
                case 6:
                    C17294z1.m21767m(2, "lastIndexOf", arrayList);
                    if (!arrayList.isEmpty()) {
                        interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    }
                    InterfaceC17229q interfaceC17229q2 = interfaceC17229qM20744a;
                    dM21447A = m21447A() - 1;
                    if (arrayList.size() > 1) {
                        interfaceC17229qM20744a6 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                        if (Double.isNaN(interfaceC17229qM20744a6.mo21455d().doubleValue())) {
                            dM21755a = m21447A() - 1;
                        } else {
                            dM21755a = C17294z1.m21755a(interfaceC17229qM20744a6.mo21455d().doubleValue());
                        }
                        dM21447A = dM21755a;
                        d11 = 0.0d;
                        if (dM21447A < 0.0d) {
                            dM21447A += (double) m21447A();
                        }
                    } else {
                        d11 = 0.0d;
                    }
                    if (dM21447A < d11) {
                        return new C17180j(dValueOf);
                    }
                    for (iMin = (int) Math.min(m21447A(), dM21447A); iMin >= 0; iMin--) {
                        if (!m21451F(iMin) && C17294z1.m21762h(m21463u(iMin), interfaceC17229q2)) {
                            return new C17180j(Double.valueOf(iMin));
                        }
                    }
                    return new C17180j(dValueOf);
                case 7:
                    if (!arrayList.isEmpty()) {
                        c17159g6 = new C17159g();
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            interfaceC17229qM20744a7 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it2.next());
                            if (!(interfaceC17229qM20744a7 instanceof C17187k)) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            c17159g6.m21464y(interfaceC17229qM20744a7);
                        }
                        iM21447A3 = c17159g6.m21447A();
                        itM21452H3 = m21452H();
                        while (itM21452H3.hasNext()) {
                            Integer next2 = itM21452H3.next();
                            c17159g6.m21450E(next2.intValue() + iM21447A3, m21463u(next2.intValue()));
                        }
                        treeMap.clear();
                        itM21452H4 = c17159g6.m21452H();
                        while (itM21452H4.hasNext()) {
                            Integer next3 = itM21452H4.next();
                            m21450E(next3.intValue(), c17159g6.m21463u(next3.intValue()));
                        }
                    }
                    return new C17180j(Double.valueOf(m21447A()));
                case 8:
                    C17294z1.m21759e(1, "map", arrayList);
                    interfaceC17229qM20744a8 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a8 instanceof C17236r) {
                        return m21447A() == 0 ? new C17159g() : C23512a.m29833m(this, c17204m2, (C17236r) interfaceC17229qM20744a8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                case 9:
                    C17294z1.m21759e(0, "pop", arrayList);
                    iM21447A4 = m21447A();
                    if (iM21447A4 != 0) {
                        int i17 = iM21447A4 - 1;
                        InterfaceC17229q interfaceC17229qM21463u = m21463u(i17);
                        m21449D(i17);
                        return interfaceC17229qM21463u;
                    }
                    return interfaceC17229qM20744a;
                case 10:
                    C17294z1.m21767m(1, "join", arrayList);
                    if (m21447A() == 0) {
                        return InterfaceC17229q.f55291E;
                    }
                    if (arrayList.isEmpty()) {
                        strMo21456e = ",";
                    } else {
                        interfaceC17229qM20744a9 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                        if (!(interfaceC17229qM20744a9 instanceof C17215o) || (interfaceC17229qM20744a9 instanceof C17278x)) {
                            strMo21456e = "";
                        } else {
                            strMo21456e = interfaceC17229qM20744a9.mo21456e();
                        }
                    }
                    return new C17243s(m21448B(strMo21456e));
                case 11:
                    if (!arrayList.isEmpty()) {
                        it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            m21464y(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it3.next()));
                        }
                    }
                    return new C17180j(Double.valueOf(m21447A()));
                case 12:
                    C17294z1.m21759e(1, "some", arrayList);
                    interfaceC17229qM20744a10 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a10 instanceof AbstractC17201m) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (m21447A() != 0) {
                        AbstractC17201m abstractC17201m2 = (AbstractC17201m) interfaceC17229qM20744a10;
                        itM21452H5 = m21452H();
                        while (itM21452H5.hasNext()) {
                            iIntValue2 = itM21452H5.next().intValue();
                            if (!m21451F(iIntValue2) && abstractC17201m2.mo21220a(c17204m2, Arrays.asList(m21463u(iIntValue2), new C17180j(Double.valueOf(iIntValue2)), this)).mo21457f().booleanValue()) {
                                return InterfaceC17229q.f55289C;
                            }
                        }
                    }
                    return InterfaceC17229q.f55290D;
                case 13:
                    C17294z1.m21767m(1, str3, arrayList);
                    if (m21447A() >= 2) {
                        ArrayList arrayListM21453I = m21453I();
                        if (arrayList.isEmpty()) {
                            abstractC17201m = null;
                        } else {
                            interfaceC17229qM20744a11 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                            if (interfaceC17229qM20744a11 instanceof AbstractC17201m) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            abstractC17201m = (AbstractC17201m) interfaceC17229qM20744a11;
                        }
                        Collections.sort(arrayListM21453I, new C16979H(abstractC17201m, c17204m2));
                        treeMap.clear();
                        it4 = arrayListM21453I.iterator();
                        i13 = 0;
                        while (it4.hasNext()) {
                            m21450E(i13, (InterfaceC17229q) it4.next());
                            i13++;
                        }
                    }
                    return this;
                case 14:
                    C17294z1.m21759e(1, "every", arrayList);
                    interfaceC17229qM20744a12 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a12 instanceof C17236r) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (m21447A() != 0) {
                        break;
                    }
                    return InterfaceC17229q.f55289C;
                case 15:
                    C17294z1.m21759e(0, "shift", arrayList);
                    if (m21447A() != 0) {
                        InterfaceC17229q interfaceC17229qM21463u2 = m21463u(0);
                        m21449D(0);
                        return interfaceC17229qM21463u2;
                    }
                    return interfaceC17229qM20744a;
                case 16:
                    C17294z1.m21767m(2, "slice", arrayList);
                    if (arrayList.isEmpty()) {
                        return mo21454c();
                    }
                    dM21447A2 = m21447A();
                    dM21755a2 = C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue());
                    if (dM21755a2 < d10) {
                        dMin = Math.max(dM21755a2 + dM21447A2, d10);
                    } else {
                        dMin = Math.min(dM21755a2, dM21447A2);
                    }
                    if (arrayList.size() == 2) {
                        dM21755a3 = C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue());
                        if (dM21755a3 < 0.0d) {
                            dM21447A2 = Math.max(dM21447A2 + dM21755a3, 0.0d);
                        } else {
                            dM21447A2 = Math.min(dM21447A2, dM21755a3);
                        }
                    }
                    c17159g7 = new C17159g();
                    for (i14 = (int) dMin; i14 < dM21447A2; i14++) {
                        c17159g7.m21464y(m21463u(i14));
                    }
                    return c17159g7;
                case 17:
                    return C23512a.m29834n(this, c17204m2, arrayList, false);
                case 18:
                    C17294z1.m21759e(0, "reverse", arrayList);
                    iM21447A5 = m21447A();
                    if (iM21447A5 != 0) {
                        for (i15 = 0; i15 < iM21447A5 / 2; i15++) {
                            if (m21451F(i15)) {
                                InterfaceC17229q interfaceC17229qM21463u3 = m21463u(i15);
                                m21450E(i15, null);
                                i16 = (iM21447A5 - 1) - i15;
                                if (m21451F(i16)) {
                                    m21450E(i15, m21463u(i16));
                                }
                                m21450E(i16, interfaceC17229qM21463u3);
                            }
                        }
                    }
                    return this;
                case 19:
                    C17294z1.m21767m(2, "indexOf", arrayList);
                    if (arrayList.isEmpty()) {
                        c17204m3 = c17204m2;
                    } else {
                        c17204m3 = c17204m2;
                        interfaceC17229qM20744a = c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(0));
                    }
                    InterfaceC17229q interfaceC17229q3 = interfaceC17229qM20744a;
                    if (arrayList.size() > 1) {
                        dM21755a4 = C17294z1.m21755a(c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue());
                        if (dM21755a4 >= m21447A()) {
                            return new C17180j(dValueOf);
                        }
                        d12 = dValueOf;
                        if (dM21755a4 < d10) {
                            dM21755a4 += (double) m21447A();
                        }
                    } else {
                        d12 = dValueOf;
                        dM21755a4 = d10;
                    }
                    itM21452H6 = m21452H();
                    while (itM21452H6.hasNext()) {
                        int iIntValue3 = itM21452H6.next().intValue();
                        d13 = iIntValue3;
                        if (d13 < dM21755a4 && C17294z1.m21762h(m21463u(iIntValue3), interfaceC17229q3)) {
                            return new C17180j(Double.valueOf(d13));
                        }
                    }
                    return new C17180j(d12);
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "filter";
        str3 = "sort";
        obj = "reduce";
        dValueOf = Double.valueOf(-1.0d);
        interfaceC17229qM20744a = InterfaceC17229q.f55292v;
        treeMap = this.f55191a;
        switch (str.hashCode()) {
            case -1776922004:
                str2 = str2;
                str5 = str5;
                str4 = "forEach";
                d10 = 0.0d;
                if (str.equals(str5)) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1354795244:
                str2 = str2;
                str4 = "forEach";
                d10 = 0.0d;
                if (str.equals("concat")) {
                    b10 = -1;
                    str5 = str5;
                } else {
                    str5 = str5;
                    b10 = 1;
                }
                break;
            case -1274492040:
                str2 = str2;
                str4 = "forEach";
                d10 = 0.0d;
                if (str.equals(str2)) {
                    b10 = -1;
                    str5 = str5;
                } else {
                    str5 = str5;
                    b10 = 2;
                }
                break;
            case -934873754:
                str4 = "forEach";
                d10 = 0.0d;
                if (str.equals(obj)) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                str2 = str2;
                str5 = str5;
                break;
            case -895859076:
                str4 = "forEach";
                d10 = 0.0d;
                if (str.equals("splice")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                str2 = str2;
                str5 = str5;
                break;
            case -678635926:
                str4 = "forEach";
                if (str.equals(str4)) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                d10 = 0.0d;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 107868:
                if (str.equals("map")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 111185:
                if (str.equals("pop")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 3267882:
                if (str.equals("join")) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 3452698:
                if (str.equals("push")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 3536116:
                if (str.equals("some")) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 3536286:
                if (str.equals(str3)) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 96891675:
                if (str.equals("every")) {
                    b10 = -1;
                } else {
                    b10 = 14;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b10 = -1;
                } else {
                    b10 = 15;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b10 = -1;
                } else {
                    b10 = 16;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b10 = -1;
                } else {
                    b10 = 17;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b10 = -1;
                } else {
                    b10 = 18;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b10 = -1;
                } else {
                    b10 = 19;
                }
                str4 = "forEach";
                d10 = 0.0d;
                break;
            default:
                b10 = -1;
                str4 = "forEach";
                d10 = 0.0d;
                break;
        }
        switch (b10) {
            case 0:
                C17294z1.m21759e(0, str5, arrayList);
                return new C17243s(m21448B(","));
            case 1:
                c17159g = (C17159g) mo21454c();
                if (!arrayList.isEmpty()) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it.next());
                        if (!(interfaceC17229qM20744a2 instanceof C17187k)) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        iM21447A = c17159g.m21447A();
                        if (interfaceC17229qM20744a2 instanceof C17159g) {
                            c17159g2 = (C17159g) interfaceC17229qM20744a2;
                            itM21452H = c17159g2.m21452H();
                            while (itM21452H.hasNext()) {
                                Integer next4 = itM21452H.next();
                                c17159g.m21450E(next4.intValue() + iM21447A, c17159g2.m21463u(next4.intValue()));
                            }
                        } else {
                            c17159g.m21450E(iM21447A, interfaceC17229qM20744a2);
                        }
                    }
                }
                return c17159g;
            case 2:
                C17294z1.m21759e(1, str2, arrayList);
                interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a3 instanceof C17236r) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (treeMap.size() == 0) {
                    return new C17159g();
                }
                c17159g3 = (C17159g) mo21454c();
                C17159g c17159gM29833m2 = C23512a.m29833m(this, c17204m2, (C17236r) interfaceC17229qM20744a3, null, Boolean.TRUE);
                c17159g4 = new C17159g();
                itM21452H2 = c17159gM29833m2.m21452H();
                while (itM21452H2.hasNext()) {
                    c17159g4.m21464y(c17159g3.m21463u(itM21452H2.next().intValue()));
                }
                return c17159g4;
            case 3:
                return C23512a.m29834n(this, c17204m2, arrayList, true);
            case 4:
                if (arrayList.isEmpty()) {
                    return new C17159g();
                }
                iM21755a = (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue());
                if (iM21755a < 0) {
                    iM21755a = Math.max(0, m21447A() + iM21755a);
                } else if (iM21755a > m21447A()) {
                    iM21755a = m21447A();
                }
                iM21447A2 = m21447A();
                c17159g5 = new C17159g();
                if (arrayList.size() > 1) {
                    iMax = Math.max(0, (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()));
                    if (iMax > 0) {
                        while (i12 < Math.min(iM21447A2, iM21755a + iMax)) {
                            c17159g5.m21464y(m21463u(iM21755a));
                            m21449D(iM21755a);
                        }
                    }
                    if (arrayList.size() > 2) {
                        i10 = 2;
                        while (i10 < arrayList.size()) {
                            interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10));
                            if (!(interfaceC17229qM20744a4 instanceof C17187k)) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            i11 = (iM21755a + i10) - 2;
                            if (i11 >= 0) {
                                throw new IllegalArgumentException(C1357c.m2282a(i11, "Invalid value index: "));
                            }
                            if (i11 >= m21447A()) {
                                m21450E(i11, interfaceC17229qM20744a4);
                                treeMap2 = treeMap;
                            } else {
                                iIntValue = ((Integer) treeMap.lastKey()).intValue();
                                while (iIntValue >= i11) {
                                    treeMap3 = treeMap;
                                    interfaceC17229q = (InterfaceC17229q) treeMap3.get(Integer.valueOf(iIntValue));
                                    if (interfaceC17229q != null) {
                                        m21450E(iIntValue + 1, interfaceC17229q);
                                        treeMap3.remove(Integer.valueOf(iIntValue));
                                    }
                                    iIntValue--;
                                    treeMap = treeMap3;
                                }
                                treeMap2 = treeMap;
                                m21450E(i11, interfaceC17229qM20744a4);
                            }
                            i10++;
                            treeMap = treeMap2;
                        }
                    }
                } else {
                    while (iM21755a < iM21447A2) {
                        c17159g5.m21464y(m21463u(iM21755a));
                        m21450E(iM21755a, null);
                        iM21755a++;
                    }
                }
                return c17159g5;
            case 5:
                C17294z1.m21759e(1, str4, arrayList);
                interfaceC17229qM20744a5 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a5 instanceof C17236r) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (treeMap.size() != 0) {
                    C23512a.m29833m(this, c17204m2, (C17236r) interfaceC17229qM20744a5, null, null);
                    return interfaceC17229qM20744a;
                }
                return interfaceC17229qM20744a;
            case 6:
                C17294z1.m21767m(2, "lastIndexOf", arrayList);
                if (!arrayList.isEmpty()) {
                    interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                }
                InterfaceC17229q interfaceC17229q4 = interfaceC17229qM20744a;
                dM21447A = m21447A() - 1;
                if (arrayList.size() > 1) {
                    interfaceC17229qM20744a6 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                    if (Double.isNaN(interfaceC17229qM20744a6.mo21455d().doubleValue())) {
                        dM21755a = m21447A() - 1;
                    } else {
                        dM21755a = C17294z1.m21755a(interfaceC17229qM20744a6.mo21455d().doubleValue());
                    }
                    dM21447A = dM21755a;
                    d11 = 0.0d;
                    if (dM21447A < 0.0d) {
                        dM21447A += (double) m21447A();
                    }
                } else {
                    d11 = 0.0d;
                }
                if (dM21447A < d11) {
                    return new C17180j(dValueOf);
                }
                while (iMin >= 0) {
                    if (!m21451F(iMin)) {
                    }
                }
                return new C17180j(dValueOf);
            case 7:
                if (!arrayList.isEmpty()) {
                    c17159g6 = new C17159g();
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        interfaceC17229qM20744a7 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it2.next());
                        if (!(interfaceC17229qM20744a7 instanceof C17187k)) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        c17159g6.m21464y(interfaceC17229qM20744a7);
                    }
                    iM21447A3 = c17159g6.m21447A();
                    itM21452H3 = m21452H();
                    while (itM21452H3.hasNext()) {
                        Integer next5 = itM21452H3.next();
                        c17159g6.m21450E(next5.intValue() + iM21447A3, m21463u(next5.intValue()));
                    }
                    treeMap.clear();
                    itM21452H4 = c17159g6.m21452H();
                    while (itM21452H4.hasNext()) {
                        Integer next6 = itM21452H4.next();
                        m21450E(next6.intValue(), c17159g6.m21463u(next6.intValue()));
                    }
                }
                return new C17180j(Double.valueOf(m21447A()));
            case 8:
                C17294z1.m21759e(1, "map", arrayList);
                interfaceC17229qM20744a8 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a8 instanceof C17236r) {
                    if (m21447A() == 0) {
                    }
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 9:
                C17294z1.m21759e(0, "pop", arrayList);
                iM21447A4 = m21447A();
                if (iM21447A4 != 0) {
                    int i18 = iM21447A4 - 1;
                    InterfaceC17229q interfaceC17229qM21463u4 = m21463u(i18);
                    m21449D(i18);
                    return interfaceC17229qM21463u4;
                }
                return interfaceC17229qM20744a;
            case 10:
                C17294z1.m21767m(1, "join", arrayList);
                if (m21447A() == 0) {
                    return InterfaceC17229q.f55291E;
                }
                if (arrayList.isEmpty()) {
                    interfaceC17229qM20744a9 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a9 instanceof C17215o) {
                        strMo21456e = "";
                    } else {
                        strMo21456e = "";
                    }
                } else {
                    strMo21456e = ",";
                }
                return new C17243s(m21448B(strMo21456e));
            case 11:
                if (!arrayList.isEmpty()) {
                    it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        m21464y(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it3.next()));
                    }
                }
                return new C17180j(Double.valueOf(m21447A()));
            case 12:
                C17294z1.m21759e(1, "some", arrayList);
                interfaceC17229qM20744a10 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a10 instanceof AbstractC17201m) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (m21447A() != 0) {
                    AbstractC17201m abstractC17201m3 = (AbstractC17201m) interfaceC17229qM20744a10;
                    itM21452H5 = m21452H();
                    while (itM21452H5.hasNext()) {
                        iIntValue2 = itM21452H5.next().intValue();
                        if (!m21451F(iIntValue2)) {
                        }
                    }
                }
                return InterfaceC17229q.f55290D;
            case 13:
                C17294z1.m21767m(1, str3, arrayList);
                if (m21447A() >= 2) {
                    ArrayList arrayListM21453I2 = m21453I();
                    if (arrayList.isEmpty()) {
                        interfaceC17229qM20744a11 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                        if (interfaceC17229qM20744a11 instanceof AbstractC17201m) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        abstractC17201m = (AbstractC17201m) interfaceC17229qM20744a11;
                    } else {
                        abstractC17201m = null;
                    }
                    Collections.sort(arrayListM21453I2, new C16979H(abstractC17201m, c17204m2));
                    treeMap.clear();
                    it4 = arrayListM21453I2.iterator();
                    i13 = 0;
                    while (it4.hasNext()) {
                        m21450E(i13, (InterfaceC17229q) it4.next());
                        i13++;
                    }
                }
                return this;
            case 14:
                C17294z1.m21759e(1, "every", arrayList);
                interfaceC17229qM20744a12 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a12 instanceof C17236r) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (m21447A() != 0) {
                    break;
                }
                return InterfaceC17229q.f55289C;
            case 15:
                C17294z1.m21759e(0, "shift", arrayList);
                if (m21447A() != 0) {
                    InterfaceC17229q interfaceC17229qM21463u5 = m21463u(0);
                    m21449D(0);
                    return interfaceC17229qM21463u5;
                }
                return interfaceC17229qM20744a;
            case 16:
                C17294z1.m21767m(2, "slice", arrayList);
                if (arrayList.isEmpty()) {
                    return mo21454c();
                }
                dM21447A2 = m21447A();
                dM21755a2 = C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue());
                if (dM21755a2 < d10) {
                    dMin = Math.max(dM21755a2 + dM21447A2, d10);
                } else {
                    dMin = Math.min(dM21755a2, dM21447A2);
                }
                if (arrayList.size() == 2) {
                    dM21755a3 = C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue());
                    if (dM21755a3 < 0.0d) {
                        dM21447A2 = Math.max(dM21447A2 + dM21755a3, 0.0d);
                    } else {
                        dM21447A2 = Math.min(dM21447A2, dM21755a3);
                    }
                }
                c17159g7 = new C17159g();
                while (i14 < dM21447A2) {
                    c17159g7.m21464y(m21463u(i14));
                }
                return c17159g7;
            case 17:
                return C23512a.m29834n(this, c17204m2, arrayList, false);
            case 18:
                C17294z1.m21759e(0, "reverse", arrayList);
                iM21447A5 = m21447A();
                if (iM21447A5 != 0) {
                    while (i15 < iM21447A5 / 2) {
                        if (m21451F(i15)) {
                            InterfaceC17229q interfaceC17229qM21463u6 = m21463u(i15);
                            m21450E(i15, null);
                            i16 = (iM21447A5 - 1) - i15;
                            if (m21451F(i16)) {
                                m21450E(i15, m21463u(i16));
                            }
                            m21450E(i16, interfaceC17229qM21463u6);
                        }
                    }
                }
                return this;
            case 19:
                C17294z1.m21767m(2, "indexOf", arrayList);
                if (arrayList.isEmpty()) {
                    c17204m3 = c17204m2;
                    interfaceC17229qM20744a = c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(0));
                } else {
                    c17204m3 = c17204m2;
                }
                InterfaceC17229q interfaceC17229q5 = interfaceC17229qM20744a;
                if (arrayList.size() > 1) {
                    dM21755a4 = C17294z1.m21755a(c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue());
                    if (dM21755a4 >= m21447A()) {
                        return new C17180j(dValueOf);
                    }
                    d12 = dValueOf;
                    if (dM21755a4 < d10) {
                        dM21755a4 += (double) m21447A();
                    }
                } else {
                    d12 = dValueOf;
                    dM21755a4 = d10;
                }
                itM21452H6 = m21452H();
                while (itM21452H6.hasNext()) {
                    int iIntValue4 = itM21452H6.next().intValue();
                    d13 = iIntValue4;
                    if (d13 < dM21755a4) {
                    }
                }
                return new C17180j(d12);
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17194l
    /* JADX INFO: renamed from: s */
    public final void mo21462s(String str, InterfaceC17229q interfaceC17229q) {
        TreeMap treeMap = this.f55192b;
        if (interfaceC17229q == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, interfaceC17229q);
        }
    }

    public final String toString() {
        return m21448B(",");
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC17229q m21463u(int i10) {
        InterfaceC17229q interfaceC17229q;
        if (i10 < m21447A()) {
            return (!m21451F(i10) || (interfaceC17229q = (InterfaceC17229q) this.f55191a.get(Integer.valueOf(i10))) == null) ? InterfaceC17229q.f55292v : interfaceC17229q;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    /* JADX INFO: renamed from: y */
    public final void m21464y(InterfaceC17229q interfaceC17229q) {
        m21450E(m21447A(), interfaceC17229q);
    }

    public C17159g(List<InterfaceC17229q> list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                m21450E(i10, list.get(i10));
            }
        }
    }

    public C17159g(InterfaceC17229q... interfaceC17229qArr) {
        this((List<InterfaceC17229q>) Arrays.asList(interfaceC17229qArr));
    }
}
