package com.apple.android.music.replayinapp;

import Bd.c;
import E1.M;
import J3.C1334e;
import K.j1;
import S.C2062f1;
import Sb.I4;
import U.InterfaceC2404d;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.HighlightReelArtwork;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.replayinapp.a;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p221k8.C5185f;
import p456wa.B0;
import p456wa.C6675e0;
import p456wa.C6677f0;
import p456wa.C6679g0;
import p456wa.C6680h;
import p456wa.C6703v;
import p456wa.E0;
import p456wa.N0;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f48520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f48521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<String, String, Unit> f48522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f48523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> f48524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> f48525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B0 f48526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ E0 f48527h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<a, Bundle, Unit> f48528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<ReplayRoomData, Unit> f48529k;

    public l(ArrayList arrayList, b bVar, p308oi.p pVar, N8.d dVar, p308oi.q qVar, p308oi.q qVar2, B0 b10, E0 e10, p308oi.p pVar2, p308oi.l lVar) {
        this.f48520a = arrayList;
        this.f48521b = bVar;
        this.f48522c = pVar;
        this.f48523d = dVar;
        this.f48524e = qVar;
        this.f48525f = qVar2;
        this.f48526g = b10;
        this.f48527h = e10;
        this.f48528j = pVar2;
        this.f48529k = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021b  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:134:0x030c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0310  */
    /* JADX WARN: Code duplicated, block: B:138:0x031c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0322  */
    /* JADX WARN: Code duplicated, block: B:143:0x032e  */
    /* JADX WARN: Code duplicated, block: B:146:0x033a  */
    /* JADX WARN: Code duplicated, block: B:147:0x033d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0349 A[PHI: r31
      0x0349: PHI (r31v11 boolean) = (r31v9 boolean), (r31v12 boolean) binds: [B:148:0x0345, B:141:0x032a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:151:0x034c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0357  */
    /* JADX WARN: Code duplicated, block: B:155:0x035a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0363  */
    /* JADX WARN: Code duplicated, block: B:159:0x0366  */
    /* JADX WARN: Code duplicated, block: B:162:0x036f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0372  */
    /* JADX WARN: Code duplicated, block: B:166:0x037d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0380  */
    /* JADX WARN: Code duplicated, block: B:170:0x038b  */
    /* JADX WARN: Code duplicated, block: B:171:0x038e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0399  */
    /* JADX WARN: Code duplicated, block: B:175:0x039c  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a4 A[PHI: r31
      0x03a4: PHI (r31v15 boolean) = 
      (r31v2 boolean)
      (r31v3 boolean)
      (r31v4 boolean)
      (r31v5 boolean)
      (r31v6 boolean)
      (r31v7 boolean)
      (r31v8 boolean)
      (r31v9 boolean)
      (r31v10 boolean)
      (r31v12 boolean)
      (r31v13 boolean)
      (r31v16 boolean)
     binds: [B:176:0x03a2, B:172:0x0396, B:168:0x0388, B:164:0x037a, B:160:0x036c, B:156:0x0360, B:152:0x0354, B:148:0x0345, B:144:0x0336, B:141:0x032a, B:136:0x0318, B:134:0x030c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:198:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:199:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:202:0x040b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x040d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0441  */
    /* JADX WARN: Code duplicated, block: B:209:0x0443  */
    /* JADX WARN: Code duplicated, block: B:212:0x0451 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0453  */
    /* JADX WARN: Code duplicated, block: B:216:0x0472 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x0474  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:227:0x04ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:279:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x012d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:73:0x0196  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x020f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0215  */
    /* JADX WARN: Failed to calculate best type for var: r10v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v30 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v30 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v30 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v30 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v45 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v45 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v45 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v45 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v51 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v51 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v51 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v51 ??, new type: com.apple.android.music.mediaapi.models.internals.Relationship
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v4, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v5, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v7, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r13v8, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r34v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.apple.android.music.mediaapi.models.internals.Relationship] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [com.apple.android.music.mediaapi.models.internals.Relationship, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v45, types: [com.apple.android.music.mediaapi.models.internals.Relationship] */
    /* JADX WARN: Type inference failed for: r7v51 */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        Meta meta;
        Map<String, Relationship> views;
        final ?? r10;
        List listM0;
        List list;
        ?? r13;
        B0 b10;
        String strA;
        boolean zEquals;
        E0 e10;
        final p308oi.p<a, Bundle, Unit> pVar;
        final ?? r11;
        final String href;
        MediaEntity mediaEntity;
        String type;
        boolean z11;
        boolean z12;
        W8.c cVar;
        int i10;
        boolean z13;
        boolean zO;
        Object objA;
        boolean z14;
        boolean zO2;
        Object objA2;
        boolean zO3;
        Object objA3;
        String str;
        List listM1;
        List list2;
        ?? r14;
        ?? r12;
        Meta meta2;
        Comparison[] comparisonOrder;
        ?? r15;
        ?? r16;
        boolean z15;
        boolean zC;
        Object objA4;
        ?? r17;
        ArrayList arrayList;
        Iterator it;
        boolean z16;
        boolean zO4;
        Object objA5;
        Attributes attributes;
        String genreName;
        MediaEntity[] entities2;
        HighlightReelArtwork highlightReelArtwork;
        InterfaceC2404d items = interfaceC2404d;
        final int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final String str2 = (String) this.f48520a.get(iIntValue);
            int iHashCode = str2.hashCode();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            O0.i.a aVar = O0.i.a.f14365a;
            final p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f48525f;
            b bVar = this.f48521b;
            final p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar2 = this.f48524e;
            N8.d dVar = this.f48523d;
            if (iHashCode != -1865828127) {
                if (iHashCode != 516576965) {
                    if (iHashCode == 1117905926 && str2.equals("minutes_listened")) {
                        interfaceC6988n2.P(-215767164);
                        interfaceC6988n2.J();
                        Unit unit = Unit.f62964a;
                    } else {
                        interfaceC6988n2.P(-212974312);
                        views = ((b.d) bVar).f48502b.getViews();
                        if (views != null) {
                            r10 = (Relationship) views.get(str2);
                        } else {
                            r10 = r10;
                        }
                        if (r10 != 0 || (entities2 = r10.getEntities()) == null) {
                            listM0 = null;
                        } else {
                            listM0 = p042bi.n.m0(entities2);
                        }
                        list = listM0;
                        r13 = interfaceC6988n2;
                        if (list != null) {
                            r13 = interfaceC6988n2;
                            if (!list.isEmpty()) {
                                b10 = this.f48526g;
                                strA = C1334e.a(b10.getId(), "-", str2);
                                zEquals = str2.equals("top-genres");
                                e10 = this.f48527h;
                                pVar = this.f48528j;
                                if (zEquals) {
                                    interfaceC6988n2.P(-212798108);
                                    arrayList = new ArrayList();
                                    it = listM0.iterator();
                                    while (it.hasNext()) {
                                        attributes = ((MediaEntity) it.next()).getAttributes();
                                        if (attributes != null) {
                                            genreName = attributes.getGenreName();
                                        } else {
                                            genreName = null;
                                        }
                                        if (genreName != null) {
                                            arrayList.add(genreName);
                                        }
                                    }
                                    String title = r10.getTitle();
                                    int year = b10.getYear();
                                    List<Bitmap> list3 = e10.f81883a;
                                    interfaceC6988n2.P(1240079349);
                                    boolean zC2 = interfaceC6988n2.C(r10);
                                    if ((iIntValue2 & 112) == 32) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    zO4 = zC2 | z16 | interfaceC6988n2.O(pVar);
                                    objA5 = interfaceC6988n2.A();
                                    if (zO4 || objA5 == c0912a) {
                                        objA5 = new p308oi.a() { // from class: wa.Z
                                            @Override // p308oi.a
                                            public final Object invoke() {
                                                String title2;
                                                Bundle bundle = new Bundle();
                                                Relationship relationship3 = r10;
                                                if (relationship3 == null || (title2 = relationship3.getTitle()) == null) {
                                                    title2 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title2);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                pVar.invoke(a.YearlyTopGenres, bundle);
                                                return Unit.f62964a;
                                            }
                                        };
                                        interfaceC6988n2.t(objA5);
                                    }
                                    interfaceC6988n2.J();
                                    r12 = r10;
                                    N0.b(year, 0, title, arrayList, list3, (p308oi.a) objA5, interfaceC6988n2);
                                    interfaceC6988n2.J();
                                    iIntValue2 = iIntValue2;
                                    aVar = aVar;
                                    dVar = dVar;
                                    r17 = interfaceC6988n2;
                                } else {
                                    if (str2.equals("year-summary-comparison")) {
                                        interfaceC6988n2.P(-211592828);
                                        if (r10 != 0 || (meta2 = r10.getMeta()) == null || (comparisonOrder = meta2.getComparisonOrder()) == null) {
                                            listM1 = null;
                                        } else {
                                            listM1 = p042bi.n.m0(comparisonOrder);
                                        }
                                        list2 = listM1;
                                        if (list2 != null || list2.isEmpty()) {
                                            r14 = interfaceC6988n2;
                                        } else {
                                            String title2 = r10.getTitle();
                                            int year2 = b10.getYear();
                                            List<Bitmap> list4 = e10.f81883a;
                                            interfaceC6988n2.P(1240125034);
                                            int i11 = iIntValue2 & 112;
                                            boolean zC3 = interfaceC6988n2.C(r10) | (i11 == 32) | interfaceC6988n2.O(qVar2);
                                            Object objA6 = interfaceC6988n2.A();
                                            if (zC3 || objA6 == c0912a) {
                                                objA6 = new p308oi.l() { // from class: wa.a0
                                                    @Override // p308oi.l
                                                    public final Object invoke(Object obj) {
                                                        String title3;
                                                        MediaEntity entity = (MediaEntity) obj;
                                                        l.g(entity, "entity");
                                                        Bundle bundle = new Bundle();
                                                        Relationship relationship3 = r10;
                                                        if (relationship3 == null || (title3 = relationship3.getTitle()) == null) {
                                                            title3 = "";
                                                        }
                                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title3);
                                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                        qVar2.invoke(0, c.l(entity), bundle);
                                                        return Unit.f62964a;
                                                    }
                                                };
                                                interfaceC6988n2.t(objA6);
                                            }
                                            p308oi.l lVar = (p308oi.l) objA6;
                                            interfaceC6988n2.J();
                                            interfaceC6988n2.P(1240143018);
                                            boolean zC4 = (i11 == 32) | interfaceC6988n2.C(r10) | interfaceC6988n2.O(pVar);
                                            Object objA7 = interfaceC6988n2.A();
                                            if (zC4 || objA7 == c0912a) {
                                                objA7 = new j1(pVar, (Relationship) r10, iIntValue);
                                                interfaceC6988n2.t(objA7);
                                            }
                                            interfaceC6988n2.J();
                                            C6703v.d(title2, listM1, listM0, year2, list4, e10.f81884b, lVar, (p308oi.l) objA7, interfaceC6988n2, 0);
                                            r14 = interfaceC6988n2;
                                        }
                                        r14.J();
                                        r12 = r10;
                                        r17 = r14;
                                    } else {
                                        iIntValue2 = iIntValue2;
                                        r11 = r10;
                                        aVar = aVar;
                                        dVar = dVar;
                                        interfaceC6988n2.P(-209531359);
                                        href = r11.getHref();
                                        mediaEntity = (MediaEntity) v.d0(listM0);
                                        if (mediaEntity != null) {
                                            type = mediaEntity.getType();
                                        } else {
                                            type = null;
                                        }
                                        if (!kotlin.jvm.internal.l.c(type, Type.SONGS.getType()) || kotlin.jvm.internal.l.c(type, Type.SONG_PERIOD_SUMMARIES.getType()) || kotlin.jvm.internal.l.c(type, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        String title3 = r11.getTitle();
                                        switch (str2.hashCode()) {
                                            case -1313771642:
                                                z12 = z11;
                                                if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24804a;
                                                }
                                                break;
                                            case -448024928:
                                                z12 = z11;
                                                if (!str2.equals("top-album-by-month")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24807b;
                                                }
                                                break;
                                            case -174341928:
                                                z12 = z11;
                                                if (!str2.equals("top-artist-by-month")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24807b;
                                                }
                                                break;
                                            case 254178921:
                                                z12 = z11;
                                                if (!str2.equals("top-playlists")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24807b;
                                                }
                                                break;
                                            case 764474398:
                                                z12 = z11;
                                                if (!str2.equals("top-songs-for-months")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24804a;
                                                }
                                                break;
                                            case 1173460170:
                                                z12 = z11;
                                                if (!str2.equals("top-song-by-month")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24804a;
                                                }
                                                break;
                                            case 1248171831:
                                                z12 = z11;
                                                if (!str2.equals("top-stations")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24807b;
                                                }
                                                break;
                                            case 1443874443:
                                                z12 = z11;
                                                if (!str2.equals("achieved-and-in-progress-milestones")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24810d;
                                                }
                                                break;
                                            case 1482131860:
                                                z12 = z11;
                                                if (!str2.equals("top-artists")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24810d;
                                                }
                                                break;
                                            case 1659122397:
                                                z12 = z11;
                                                if (!str2.equals("achieved-milestones")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24810d;
                                                }
                                                break;
                                            case 1704312668:
                                                z12 = z11;
                                                if (!str2.equals("top-albums")) {
                                                    cVar = W8.c.f24810d;
                                                } else {
                                                    cVar = W8.c.f24807b;
                                                }
                                                break;
                                            default:
                                                z12 = z11;
                                                cVar = W8.c.f24810d;
                                                break;
                                        }
                                        W8.c cVar2 = cVar;
                                        int iHashCode2 = str2.hashCode();
                                        int i12 = (iHashCode2 != -1313771642 ? str2.equals(BaseProfileEpoxyController.TOP_SONGS) : iHashCode2 == 764474398 ? str2.equals("top-songs-for-months") : iHashCode2 == 1173460170 && str2.equals("top-song-by-month")) ? 4 : 1;
                                        interfaceC6988n2.P(1240191027);
                                        boolean zC5 = interfaceC6988n2.C(b10) | interfaceC6988n2.C(listM0) | interfaceC6988n2.O(href) | interfaceC6988n2.O(str2);
                                        i10 = iIntValue2 & 112;
                                        if (i10 == 32) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        zO = zC5 | z13 | interfaceC6988n2.O(this.f48529k);
                                        objA = interfaceC6988n2.A();
                                        if (!zO || objA == c0912a) {
                                            final B0 b11 = this.f48526g;
                                            final p308oi.l<ReplayRoomData, Unit> lVar2 = this.f48529k;
                                            final List list5 = listM0;
                                            p308oi.a aVar2 = new p308oi.a() { // from class: wa.b0
                                                @Override // p308oi.a
                                                public final Object invoke() {
                                                    a aVarC;
                                                    MediaEntity mediaEntity2 = (MediaEntity) v.d0(list5);
                                                    String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                    String str3 = href;
                                                    if (str3 != null && type2 != null) {
                                                        B0 b12 = b11;
                                                        if (b12 instanceof C6666a) {
                                                            a.Companion.getClass();
                                                            aVarC = a.C0564a.a(type2);
                                                        } else if (b12 instanceof C6690m) {
                                                            a.Companion.getClass();
                                                            aVarC = a.C0564a.b(type2);
                                                        } else {
                                                            a.Companion.getClass();
                                                            aVarC = a.C0564a.c(type2, false);
                                                        }
                                                        a aVar3 = aVarC;
                                                        lVar2.invoke(new ReplayRoomData(str2, str3, type2, b12.getId(), aVar3, b12.getYear(), b12 instanceof C6690m ? Integer.valueOf(((C6690m) b12).f82109f) : null, iIntValue));
                                                    }
                                                    return Unit.f62964a;
                                                }
                                            };
                                            iIntValue = iIntValue;
                                            listM0 = list5;
                                            interfaceC6988n2.t(aVar2);
                                            objA = aVar2;
                                        } else {
                                            iIntValue = iIntValue;
                                        }
                                        p308oi.a aVar3 = (p308oi.a) objA;
                                        interfaceC6988n2.J();
                                        interfaceC6988n2.P(1240251771);
                                        boolean zC6 = interfaceC6988n2.C(r34);
                                        if (i10 == 32) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        zO2 = zC6 | z14 | interfaceC6988n2.O(qVar2);
                                        objA2 = interfaceC6988n2.A();
                                        if (zO2 || objA2 == c0912a) {
                                            objA2 = new p308oi.q() { // from class: wa.c0
                                                @Override // p308oi.q
                                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                    Integer num3 = (Integer) obj;
                                                    num3.intValue();
                                                    List entities3 = (List) obj2;
                                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                    l.g(entities3, "entities");
                                                    l.g(targetType, "targetType");
                                                    Bundle bundle = new Bundle();
                                                    String title4 = r11.getTitle();
                                                    if (title4 == null) {
                                                        title4 = "";
                                                    }
                                                    bundle.putString("KEY_RELATIONSHIP_TITLE", title4);
                                                    bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                    qVar2.invoke(num3, entities3, bundle);
                                                    return Unit.f62964a;
                                                }
                                            };
                                            interfaceC6988n2.t(objA2);
                                        }
                                        p308oi.q qVar3 = (p308oi.q) objA2;
                                        interfaceC6988n2.J();
                                        interfaceC6988n2.P(1240272768);
                                        zO3 = interfaceC6988n2.O(qVar);
                                        objA3 = interfaceC6988n2.A();
                                        if (zO3 || objA3 == c0912a) {
                                            objA3 = new p308oi.p() { // from class: wa.d0
                                                @Override // p308oi.p
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Integer num3 = (Integer) obj;
                                                    num3.intValue();
                                                    List entities3 = (List) obj2;
                                                    l.g(entities3, "entities");
                                                    qVar.invoke(num3, entities3, null);
                                                    return Unit.f62964a;
                                                }
                                            };
                                            interfaceC6988n2.t(objA3);
                                        }
                                        interfaceC6988n2.J();
                                        c0912a = c0912a;
                                        I4.a(null, title3, null, listM0, cVar2, i12, z12, false, z12, strA, null, aVar3, qVar3, (p308oi.p) objA3, false, interfaceC6988n2, 0, 0, 35085);
                                        str = strA;
                                        ?? r18 = interfaceC6988n2;
                                        r18.J();
                                        r16 = r34;
                                        r15 = r18;
                                    }
                                    M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                                    r13 = r15;
                                    if (dVar != null) {
                                        Integer numValueOf = Integer.valueOf(iIntValue);
                                        r15.P(1240289543);
                                        boolean zO5 = r15.O(str);
                                        if ((iIntValue2 & 112) == 32) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        zC = r15.C(dVar) | zO5 | z15 | r15.C(r16);
                                        objA4 = r15.A();
                                        if (zC || objA4 == c0912a) {
                                            C6677f0 c6677f0 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                            r15.t(c6677f0);
                                            objA4 = c6677f0;
                                        }
                                        r15.J();
                                        V.f(str, numValueOf, (p308oi.p) objA4, r15);
                                        r13 = r15;
                                    }
                                }
                                str = strA;
                                r16 = r12;
                                r15 = r17;
                                M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                                r13 = r15;
                                if (dVar != null) {
                                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                                    r15.P(1240289543);
                                    boolean zO6 = r15.O(str);
                                    if ((iIntValue2 & 112) == 32) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    zC = r15.C(dVar) | zO6 | z15 | r15.C(r16);
                                    objA4 = r15.A();
                                    if (zC) {
                                        C6677f0 c6677f1 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                        r15.t(c6677f1);
                                        objA4 = c6677f1;
                                    } else {
                                        C6677f0 c6677f2 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                        r15.t(c6677f2);
                                        objA4 = c6677f2;
                                    }
                                    r15.J();
                                    V.f(str, numValueOf2, (p308oi.p) objA4, r15);
                                    r13 = r15;
                                }
                            }
                        }
                        r13.J();
                        Unit unit2 = Unit.f62964a;
                    }
                } else if (str2.equals("highlight_reel")) {
                    interfaceC6988n2.P(-217134543);
                    Meta meta3 = ((b.d) bVar).f48502b.getMeta();
                    HighlightReel highlightReel = meta3 != null ? meta3.getHighlightReel() : null;
                    String url = highlightReel != null ? highlightReel.getUrl() : null;
                    if (highlightReel != null && url != null) {
                        String title4 = highlightReel.getTitle();
                        String ctaTitle = highlightReel.getCtaTitle();
                        Map<String, HighlightReelArtwork> artwork = highlightReel.getArtwork();
                        C6680h.a(null, title4, ctaTitle, url, (artwork == null || (highlightReelArtwork = artwork.get(HighlightReelArtwork.MOBILE_FLAVOR)) == null) ? null : highlightReelArtwork.getUrl(), this.f48522c, interfaceC6988n2, 0);
                        String strS = O1.q.s(interfaceC6988n2, R.string.replay_highlight_reel_target_id);
                        interfaceC6988n2.P(1239949160);
                        boolean zO7 = interfaceC6988n2.O(strS) | interfaceC6988n2.O(title4) | interfaceC6988n2.C(dVar);
                        Object objA8 = interfaceC6988n2.A();
                        if (zO7 || objA8 == c0912a) {
                            objA8 = new C6675e0(strS, title4, dVar, null);
                            interfaceC6988n2.t(objA8);
                        }
                        interfaceC6988n2.J();
                        V.g(strS, (p308oi.p) objA8, interfaceC6988n2);
                    }
                    interfaceC6988n2.J();
                    Unit unit3 = Unit.f62964a;
                } else {
                    interfaceC6988n2.P(-212974312);
                    views = ((b.d) bVar).f48502b.getViews();
                    if (views != null) {
                        r10 = (Relationship) views.get(str2);
                    } else {
                        r10 = r10;
                    }
                    if (r10 != 0) {
                        listM0 = null;
                    } else {
                        listM0 = null;
                    }
                    list = listM0;
                    r13 = interfaceC6988n2;
                    if (list != null) {
                        r13 = interfaceC6988n2;
                        if (!list.isEmpty()) {
                            b10 = this.f48526g;
                            strA = C1334e.a(b10.getId(), "-", str2);
                            zEquals = str2.equals("top-genres");
                            e10 = this.f48527h;
                            pVar = this.f48528j;
                            if (zEquals) {
                                interfaceC6988n2.P(-212798108);
                                arrayList = new ArrayList();
                                it = listM0.iterator();
                                while (it.hasNext()) {
                                    attributes = ((MediaEntity) it.next()).getAttributes();
                                    if (attributes != null) {
                                        genreName = attributes.getGenreName();
                                    } else {
                                        genreName = null;
                                    }
                                    if (genreName != null) {
                                        arrayList.add(genreName);
                                    }
                                }
                                String title5 = r10.getTitle();
                                int year3 = b10.getYear();
                                List<Bitmap> list6 = e10.f81883a;
                                interfaceC6988n2.P(1240079349);
                                boolean zC7 = interfaceC6988n2.C(r10);
                                if ((iIntValue2 & 112) == 32) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                zO4 = zC7 | z16 | interfaceC6988n2.O(pVar);
                                objA5 = interfaceC6988n2.A();
                                if (zO4) {
                                    objA5 = new p308oi.a() { // from class: wa.Z
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            String title6;
                                            Bundle bundle = new Bundle();
                                            Relationship relationship3 = r10;
                                            if (relationship3 == null || (title6 = relationship3.getTitle()) == null) {
                                                title6 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title6);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            pVar.invoke(a.YearlyTopGenres, bundle);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA5);
                                } else {
                                    objA5 = new p308oi.a() { // from class: wa.Z
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            String title6;
                                            Bundle bundle = new Bundle();
                                            Relationship relationship3 = r10;
                                            if (relationship3 == null || (title6 = relationship3.getTitle()) == null) {
                                                title6 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title6);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            pVar.invoke(a.YearlyTopGenres, bundle);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA5);
                                }
                                interfaceC6988n2.J();
                                r12 = r10;
                                N0.b(year3, 0, title5, arrayList, list6, (p308oi.a) objA5, interfaceC6988n2);
                                interfaceC6988n2.J();
                                iIntValue2 = iIntValue2;
                                aVar = aVar;
                                dVar = dVar;
                                r17 = interfaceC6988n2;
                            } else {
                                if (str2.equals("year-summary-comparison")) {
                                    interfaceC6988n2.P(-211592828);
                                    if (r10 != 0) {
                                        listM1 = null;
                                    } else {
                                        listM1 = null;
                                    }
                                    list2 = listM1;
                                    if (list2 != null) {
                                        r14 = interfaceC6988n2;
                                    } else {
                                        r14 = interfaceC6988n2;
                                    }
                                    r14.J();
                                    r12 = r10;
                                    r17 = r14;
                                } else {
                                    iIntValue2 = iIntValue2;
                                    r11 = r10;
                                    aVar = aVar;
                                    dVar = dVar;
                                    interfaceC6988n2.P(-209531359);
                                    href = r11.getHref();
                                    mediaEntity = (MediaEntity) v.d0(listM0);
                                    if (mediaEntity != null) {
                                        type = mediaEntity.getType();
                                    } else {
                                        type = null;
                                    }
                                    if (kotlin.jvm.internal.l.c(type, Type.SONGS.getType())) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    String title6 = r11.getTitle();
                                    switch (str2.hashCode()) {
                                        case -1313771642:
                                            z12 = z11;
                                            if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                                cVar = W8.c.f24804a;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case -448024928:
                                            z12 = z11;
                                            if (!str2.equals("top-album-by-month")) {
                                                cVar = W8.c.f24807b;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case -174341928:
                                            z12 = z11;
                                            if (!str2.equals("top-artist-by-month")) {
                                                cVar = W8.c.f24807b;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 254178921:
                                            z12 = z11;
                                            if (!str2.equals("top-playlists")) {
                                                cVar = W8.c.f24807b;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 764474398:
                                            z12 = z11;
                                            if (!str2.equals("top-songs-for-months")) {
                                                cVar = W8.c.f24804a;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1173460170:
                                            z12 = z11;
                                            if (!str2.equals("top-song-by-month")) {
                                                cVar = W8.c.f24804a;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1248171831:
                                            z12 = z11;
                                            if (!str2.equals("top-stations")) {
                                                cVar = W8.c.f24807b;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1443874443:
                                            z12 = z11;
                                            if (!str2.equals("achieved-and-in-progress-milestones")) {
                                                cVar = W8.c.f24810d;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1482131860:
                                            z12 = z11;
                                            if (!str2.equals("top-artists")) {
                                                cVar = W8.c.f24810d;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1659122397:
                                            z12 = z11;
                                            if (!str2.equals("achieved-milestones")) {
                                                cVar = W8.c.f24810d;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        case 1704312668:
                                            z12 = z11;
                                            if (!str2.equals("top-albums")) {
                                                cVar = W8.c.f24807b;
                                            } else {
                                                cVar = W8.c.f24810d;
                                            }
                                            break;
                                        default:
                                            z12 = z11;
                                            cVar = W8.c.f24810d;
                                            break;
                                    }
                                    W8.c cVar3 = cVar;
                                    int iHashCode3 = str2.hashCode();
                                    if (iHashCode3 != -1313771642) {
                                    }
                                    interfaceC6988n2.P(1240191027);
                                    boolean zC8 = interfaceC6988n2.C(b10) | interfaceC6988n2.C(listM0) | interfaceC6988n2.O(href) | interfaceC6988n2.O(str2);
                                    i10 = iIntValue2 & 112;
                                    if (i10 == 32) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    zO = zC8 | z13 | interfaceC6988n2.O(this.f48529k);
                                    objA = interfaceC6988n2.A();
                                    if (zO) {
                                        final B0 b12 = this.f48526g;
                                        final p308oi.l lVar3 = this.f48529k;
                                        final List list7 = listM0;
                                        p308oi.a aVar4 = new p308oi.a() { // from class: wa.b0
                                            @Override // p308oi.a
                                            public final Object invoke() {
                                                a aVarC;
                                                MediaEntity mediaEntity2 = (MediaEntity) v.d0(list7);
                                                String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                String str3 = href;
                                                if (str3 != null && type2 != null) {
                                                    B0 b13 = b12;
                                                    if (b13 instanceof C6666a) {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.a(type2);
                                                    } else if (b13 instanceof C6690m) {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.b(type2);
                                                    } else {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.c(type2, false);
                                                    }
                                                    a aVar5 = aVarC;
                                                    lVar3.invoke(new ReplayRoomData(str2, str3, type2, b13.getId(), aVar5, b13.getYear(), b13 instanceof C6690m ? Integer.valueOf(((C6690m) b13).f82109f) : null, iIntValue));
                                                }
                                                return Unit.f62964a;
                                            }
                                        };
                                        iIntValue = iIntValue;
                                        listM0 = list7;
                                        interfaceC6988n2.t(aVar4);
                                        objA = aVar4;
                                    } else {
                                        final B0 b13 = this.f48526g;
                                        final p308oi.l lVar4 = this.f48529k;
                                        final List list8 = listM0;
                                        p308oi.a aVar5 = new p308oi.a() { // from class: wa.b0
                                            @Override // p308oi.a
                                            public final Object invoke() {
                                                a aVarC;
                                                MediaEntity mediaEntity2 = (MediaEntity) v.d0(list8);
                                                String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                String str3 = href;
                                                if (str3 != null && type2 != null) {
                                                    B0 b14 = b13;
                                                    if (b14 instanceof C6666a) {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.a(type2);
                                                    } else if (b14 instanceof C6690m) {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.b(type2);
                                                    } else {
                                                        a.Companion.getClass();
                                                        aVarC = a.C0564a.c(type2, false);
                                                    }
                                                    a aVar6 = aVarC;
                                                    lVar4.invoke(new ReplayRoomData(str2, str3, type2, b14.getId(), aVar6, b14.getYear(), b14 instanceof C6690m ? Integer.valueOf(((C6690m) b14).f82109f) : null, iIntValue));
                                                }
                                                return Unit.f62964a;
                                            }
                                        };
                                        iIntValue = iIntValue;
                                        listM0 = list8;
                                        interfaceC6988n2.t(aVar5);
                                        objA = aVar5;
                                    }
                                    p308oi.a aVar6 = (p308oi.a) objA;
                                    interfaceC6988n2.J();
                                    interfaceC6988n2.P(1240251771);
                                    boolean zC9 = interfaceC6988n2.C(r34);
                                    if (i10 == 32) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    zO2 = zC9 | z14 | interfaceC6988n2.O(qVar2);
                                    objA2 = interfaceC6988n2.A();
                                    if (zO2) {
                                        objA2 = new p308oi.q() { // from class: wa.c0
                                            @Override // p308oi.q
                                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                l.g(entities3, "entities");
                                                l.g(targetType, "targetType");
                                                Bundle bundle = new Bundle();
                                                String title7 = r11.getTitle();
                                                if (title7 == null) {
                                                    title7 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                qVar2.invoke(num3, entities3, bundle);
                                                return Unit.f62964a;
                                            }
                                        };
                                        interfaceC6988n2.t(objA2);
                                    } else {
                                        objA2 = new p308oi.q() { // from class: wa.c0
                                            @Override // p308oi.q
                                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                l.g(entities3, "entities");
                                                l.g(targetType, "targetType");
                                                Bundle bundle = new Bundle();
                                                String title7 = r11.getTitle();
                                                if (title7 == null) {
                                                    title7 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                qVar2.invoke(num3, entities3, bundle);
                                                return Unit.f62964a;
                                            }
                                        };
                                        interfaceC6988n2.t(objA2);
                                    }
                                    p308oi.q qVar4 = (p308oi.q) objA2;
                                    interfaceC6988n2.J();
                                    interfaceC6988n2.P(1240272768);
                                    zO3 = interfaceC6988n2.O(qVar);
                                    objA3 = interfaceC6988n2.A();
                                    if (zO3) {
                                        objA3 = new p308oi.p() { // from class: wa.d0
                                            @Override // p308oi.p
                                            public final Object invoke(Object obj, Object obj2) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                l.g(entities3, "entities");
                                                qVar.invoke(num3, entities3, null);
                                                return Unit.f62964a;
                                            }
                                        };
                                        interfaceC6988n2.t(objA3);
                                    } else {
                                        objA3 = new p308oi.p() { // from class: wa.d0
                                            @Override // p308oi.p
                                            public final Object invoke(Object obj, Object obj2) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                l.g(entities3, "entities");
                                                qVar.invoke(num3, entities3, null);
                                                return Unit.f62964a;
                                            }
                                        };
                                        interfaceC6988n2.t(objA3);
                                    }
                                    interfaceC6988n2.J();
                                    c0912a = c0912a;
                                    I4.a(null, title6, null, listM0, cVar3, i12, z12, false, z12, strA, null, aVar6, qVar4, (p308oi.p) objA3, false, interfaceC6988n2, 0, 0, 35085);
                                    str = strA;
                                    ?? r19 = interfaceC6988n2;
                                    r19.J();
                                    r16 = r34;
                                    r15 = r19;
                                }
                                M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                                r13 = r15;
                                if (dVar != null) {
                                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                                    r15.P(1240289543);
                                    boolean zO8 = r15.O(str);
                                    if ((iIntValue2 & 112) == 32) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    zC = r15.C(dVar) | zO8 | z15 | r15.C(r16);
                                    objA4 = r15.A();
                                    if (zC) {
                                        C6677f0 c6677f3 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                        r15.t(c6677f3);
                                        objA4 = c6677f3;
                                    } else {
                                        C6677f0 c6677f4 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                        r15.t(c6677f4);
                                        objA4 = c6677f4;
                                    }
                                    r15.J();
                                    V.f(str, numValueOf3, (p308oi.p) objA4, r15);
                                    r13 = r15;
                                }
                            }
                            str = strA;
                            r16 = r12;
                            r15 = r17;
                            M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                            r13 = r15;
                            if (dVar != null) {
                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                r15.P(1240289543);
                                boolean zO9 = r15.O(str);
                                if ((iIntValue2 & 112) == 32) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                zC = r15.C(dVar) | zO9 | z15 | r15.C(r16);
                                objA4 = r15.A();
                                if (zC) {
                                    C6677f0 c6677f5 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                    r15.t(c6677f5);
                                    objA4 = c6677f5;
                                } else {
                                    C6677f0 c6677f6 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                    r15.t(c6677f6);
                                    objA4 = c6677f6;
                                }
                                r15.J();
                                V.f(str, numValueOf4, (p308oi.p) objA4, r15);
                                r13 = r15;
                            }
                        }
                    }
                    r13.J();
                    Unit unit4 = Unit.f62964a;
                }
            } else if (str2.equals("playlists")) {
                int i13 = iIntValue2;
                interfaceC6988n2.P(-215380191);
                b.d dVar2 = (b.d) bVar;
                Map<String, Relationship> relationships = dVar2.f48502b.getRelationships();
                final String title7 = (relationships == null || (relationship2 = relationships.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) == null || (meta = relationship2.getMeta()) == null) ? null : meta.getTitle();
                Map<String, Relationship> relationships2 = dVar2.f48502b.getRelationships();
                List listM2 = (relationships2 == null || (relationship = relationships2.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : p042bi.n.m0(entities);
                List list9 = listM2;
                ?? r110 = interfaceC6988n2;
                if (list9 != null) {
                    r110 = interfaceC6988n2;
                    if (!list9.isEmpty()) {
                        W8.c cVar4 = W8.c.full;
                        interfaceC6988n2.P(1240001206);
                        int i14 = i13 & 112;
                        boolean zO10 = interfaceC6988n2.O(title7) | (i14 == 32) | interfaceC6988n2.O(qVar2);
                        Object objA9 = interfaceC6988n2.A();
                        if (zO10 || objA9 == c0912a) {
                            objA9 = new p308oi.q() { // from class: wa.Y
                                @Override // p308oi.q
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Integer num3 = (Integer) obj;
                                    num3.intValue();
                                    List entities3 = (List) obj2;
                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                    l.g(entities3, "entities");
                                    l.g(targetType, "targetType");
                                    Bundle bundle = new Bundle();
                                    bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                    bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                    qVar2.invoke(num3, entities3, bundle);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA9);
                        }
                        p308oi.q qVar5 = (p308oi.q) objA9;
                        interfaceC6988n2.J();
                        interfaceC6988n2.P(1240019792);
                        boolean zO11 = interfaceC6988n2.O(qVar);
                        Object objA10 = interfaceC6988n2.A();
                        if (zO11 || objA10 == c0912a) {
                            z10 = true;
                            objA10 = new C5185f(qVar, 1);
                            interfaceC6988n2.t(objA10);
                        } else {
                            z10 = true;
                        }
                        interfaceC6988n2.J();
                        I4.a(null, title7, null, listM2, cVar4, 0, false, false, false, "seeAll", null, null, qVar5, (p308oi.p) objA10, false, interfaceC6988n2, 196608, 6, 39885);
                        ?? r111 = interfaceC6988n2;
                        M.c(C2062f1.f(aVar, M.f(r111, R.dimen.super_hero_margin_bottom)), r111);
                        Integer numValueOf5 = Integer.valueOf(iIntValue);
                        r111.P(1240031296);
                        boolean zO12 = (i14 == 32 ? z10 : false) | r111.O(title7) | r111.C(dVar);
                        Object objA11 = r111.A();
                        if (zO12 || objA11 == c0912a) {
                            objA11 = new C6679g0(iIntValue, title7, dVar, null);
                            r111.t(objA11);
                        }
                        r111.J();
                        V.g(numValueOf5, (p308oi.p) objA11, r111);
                        r110 = r111;
                    }
                }
                r110.J();
                Unit unit5 = Unit.f62964a;
            } else {
                interfaceC6988n2.P(-212974312);
                views = ((b.d) bVar).f48502b.getViews();
                if (views != null) {
                    r10 = (Relationship) views.get(str2);
                } else {
                    r10 = r10;
                }
                if (r10 != 0) {
                    listM0 = null;
                } else {
                    listM0 = null;
                }
                list = listM0;
                r13 = interfaceC6988n2;
                if (list != null) {
                    r13 = interfaceC6988n2;
                    if (!list.isEmpty()) {
                        b10 = this.f48526g;
                        strA = C1334e.a(b10.getId(), "-", str2);
                        zEquals = str2.equals("top-genres");
                        e10 = this.f48527h;
                        pVar = this.f48528j;
                        if (zEquals) {
                            interfaceC6988n2.P(-212798108);
                            arrayList = new ArrayList();
                            it = listM0.iterator();
                            while (it.hasNext()) {
                                attributes = ((MediaEntity) it.next()).getAttributes();
                                if (attributes != null) {
                                    genreName = attributes.getGenreName();
                                } else {
                                    genreName = null;
                                }
                                if (genreName != null) {
                                    arrayList.add(genreName);
                                }
                            }
                            String title8 = r10.getTitle();
                            int year4 = b10.getYear();
                            List<Bitmap> list10 = e10.f81883a;
                            interfaceC6988n2.P(1240079349);
                            boolean zC10 = interfaceC6988n2.C(r10);
                            if ((iIntValue2 & 112) == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zO4 = zC10 | z16 | interfaceC6988n2.O(pVar);
                            objA5 = interfaceC6988n2.A();
                            if (zO4) {
                                objA5 = new p308oi.a() { // from class: wa.Z
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        String title9;
                                        Bundle bundle = new Bundle();
                                        Relationship relationship3 = r10;
                                        if (relationship3 == null || (title9 = relationship3.getTitle()) == null) {
                                            title9 = "";
                                        }
                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title9);
                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                        pVar.invoke(a.YearlyTopGenres, bundle);
                                        return Unit.f62964a;
                                    }
                                };
                                interfaceC6988n2.t(objA5);
                            } else {
                                objA5 = new p308oi.a() { // from class: wa.Z
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        String title9;
                                        Bundle bundle = new Bundle();
                                        Relationship relationship3 = r10;
                                        if (relationship3 == null || (title9 = relationship3.getTitle()) == null) {
                                            title9 = "";
                                        }
                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title9);
                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                        pVar.invoke(a.YearlyTopGenres, bundle);
                                        return Unit.f62964a;
                                    }
                                };
                                interfaceC6988n2.t(objA5);
                            }
                            interfaceC6988n2.J();
                            r12 = r10;
                            N0.b(year4, 0, title8, arrayList, list10, (p308oi.a) objA5, interfaceC6988n2);
                            interfaceC6988n2.J();
                            iIntValue2 = iIntValue2;
                            aVar = aVar;
                            dVar = dVar;
                            r17 = interfaceC6988n2;
                        } else {
                            if (str2.equals("year-summary-comparison")) {
                                interfaceC6988n2.P(-211592828);
                                if (r10 != 0) {
                                    listM1 = null;
                                } else {
                                    listM1 = null;
                                }
                                list2 = listM1;
                                if (list2 != null) {
                                    r14 = interfaceC6988n2;
                                } else {
                                    r14 = interfaceC6988n2;
                                }
                                r14.J();
                                r12 = r10;
                                r17 = r14;
                            } else {
                                iIntValue2 = iIntValue2;
                                r11 = r10;
                                aVar = aVar;
                                dVar = dVar;
                                interfaceC6988n2.P(-209531359);
                                href = r11.getHref();
                                mediaEntity = (MediaEntity) v.d0(listM0);
                                if (mediaEntity != null) {
                                    type = mediaEntity.getType();
                                } else {
                                    type = null;
                                }
                                if (kotlin.jvm.internal.l.c(type, Type.SONGS.getType())) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                String title9 = r11.getTitle();
                                switch (str2.hashCode()) {
                                    case -1313771642:
                                        z12 = z11;
                                        if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                            cVar = W8.c.f24804a;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case -448024928:
                                        z12 = z11;
                                        if (!str2.equals("top-album-by-month")) {
                                            cVar = W8.c.f24807b;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case -174341928:
                                        z12 = z11;
                                        if (!str2.equals("top-artist-by-month")) {
                                            cVar = W8.c.f24807b;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 254178921:
                                        z12 = z11;
                                        if (!str2.equals("top-playlists")) {
                                            cVar = W8.c.f24807b;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 764474398:
                                        z12 = z11;
                                        if (!str2.equals("top-songs-for-months")) {
                                            cVar = W8.c.f24804a;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1173460170:
                                        z12 = z11;
                                        if (!str2.equals("top-song-by-month")) {
                                            cVar = W8.c.f24804a;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1248171831:
                                        z12 = z11;
                                        if (!str2.equals("top-stations")) {
                                            cVar = W8.c.f24807b;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1443874443:
                                        z12 = z11;
                                        if (!str2.equals("achieved-and-in-progress-milestones")) {
                                            cVar = W8.c.f24810d;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1482131860:
                                        z12 = z11;
                                        if (!str2.equals("top-artists")) {
                                            cVar = W8.c.f24810d;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1659122397:
                                        z12 = z11;
                                        if (!str2.equals("achieved-milestones")) {
                                            cVar = W8.c.f24810d;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    case 1704312668:
                                        z12 = z11;
                                        if (!str2.equals("top-albums")) {
                                            cVar = W8.c.f24807b;
                                        } else {
                                            cVar = W8.c.f24810d;
                                        }
                                        break;
                                    default:
                                        z12 = z11;
                                        cVar = W8.c.f24810d;
                                        break;
                                }
                                W8.c cVar5 = cVar;
                                int iHashCode4 = str2.hashCode();
                                if (iHashCode4 != -1313771642) {
                                }
                                interfaceC6988n2.P(1240191027);
                                boolean zC11 = interfaceC6988n2.C(b10) | interfaceC6988n2.C(listM0) | interfaceC6988n2.O(href) | interfaceC6988n2.O(str2);
                                i10 = iIntValue2 & 112;
                                if (i10 == 32) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                zO = zC11 | z13 | interfaceC6988n2.O(this.f48529k);
                                objA = interfaceC6988n2.A();
                                if (zO) {
                                    final B0 b14 = this.f48526g;
                                    final p308oi.l lVar5 = this.f48529k;
                                    final List list11 = listM0;
                                    p308oi.a aVar7 = new p308oi.a() { // from class: wa.b0
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            a aVarC;
                                            MediaEntity mediaEntity2 = (MediaEntity) v.d0(list11);
                                            String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                            String str3 = href;
                                            if (str3 != null && type2 != null) {
                                                B0 b15 = b14;
                                                if (b15 instanceof C6666a) {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.a(type2);
                                                } else if (b15 instanceof C6690m) {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.b(type2);
                                                } else {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.c(type2, false);
                                                }
                                                a aVar8 = aVarC;
                                                lVar5.invoke(new ReplayRoomData(str2, str3, type2, b15.getId(), aVar8, b15.getYear(), b15 instanceof C6690m ? Integer.valueOf(((C6690m) b15).f82109f) : null, iIntValue));
                                            }
                                            return Unit.f62964a;
                                        }
                                    };
                                    iIntValue = iIntValue;
                                    listM0 = list11;
                                    interfaceC6988n2.t(aVar7);
                                    objA = aVar7;
                                } else {
                                    final B0 b15 = this.f48526g;
                                    final p308oi.l lVar6 = this.f48529k;
                                    final List list12 = listM0;
                                    p308oi.a aVar8 = new p308oi.a() { // from class: wa.b0
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            a aVarC;
                                            MediaEntity mediaEntity2 = (MediaEntity) v.d0(list12);
                                            String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                            String str3 = href;
                                            if (str3 != null && type2 != null) {
                                                B0 b16 = b15;
                                                if (b16 instanceof C6666a) {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.a(type2);
                                                } else if (b16 instanceof C6690m) {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.b(type2);
                                                } else {
                                                    a.Companion.getClass();
                                                    aVarC = a.C0564a.c(type2, false);
                                                }
                                                a aVar9 = aVarC;
                                                lVar6.invoke(new ReplayRoomData(str2, str3, type2, b16.getId(), aVar9, b16.getYear(), b16 instanceof C6690m ? Integer.valueOf(((C6690m) b16).f82109f) : null, iIntValue));
                                            }
                                            return Unit.f62964a;
                                        }
                                    };
                                    iIntValue = iIntValue;
                                    listM0 = list12;
                                    interfaceC6988n2.t(aVar8);
                                    objA = aVar8;
                                }
                                p308oi.a aVar9 = (p308oi.a) objA;
                                interfaceC6988n2.J();
                                interfaceC6988n2.P(1240251771);
                                boolean zC12 = interfaceC6988n2.C(r34);
                                if (i10 == 32) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                zO2 = zC12 | z14 | interfaceC6988n2.O(qVar2);
                                objA2 = interfaceC6988n2.A();
                                if (zO2) {
                                    objA2 = new p308oi.q() { // from class: wa.c0
                                        @Override // p308oi.q
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                            l.g(entities3, "entities");
                                            l.g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            String title10 = r11.getTitle();
                                            if (title10 == null) {
                                                title10 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title10);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            qVar2.invoke(num3, entities3, bundle);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA2);
                                } else {
                                    objA2 = new p308oi.q() { // from class: wa.c0
                                        @Override // p308oi.q
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                            l.g(entities3, "entities");
                                            l.g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            String title10 = r11.getTitle();
                                            if (title10 == null) {
                                                title10 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title10);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            qVar2.invoke(num3, entities3, bundle);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA2);
                                }
                                p308oi.q qVar6 = (p308oi.q) objA2;
                                interfaceC6988n2.J();
                                interfaceC6988n2.P(1240272768);
                                zO3 = interfaceC6988n2.O(qVar);
                                objA3 = interfaceC6988n2.A();
                                if (zO3) {
                                    objA3 = new p308oi.p() { // from class: wa.d0
                                        @Override // p308oi.p
                                        public final Object invoke(Object obj, Object obj2) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            l.g(entities3, "entities");
                                            qVar.invoke(num3, entities3, null);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA3);
                                } else {
                                    objA3 = new p308oi.p() { // from class: wa.d0
                                        @Override // p308oi.p
                                        public final Object invoke(Object obj, Object obj2) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            l.g(entities3, "entities");
                                            qVar.invoke(num3, entities3, null);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA3);
                                }
                                interfaceC6988n2.J();
                                c0912a = c0912a;
                                I4.a(null, title9, null, listM0, cVar5, i12, z12, false, z12, strA, null, aVar9, qVar6, (p308oi.p) objA3, false, interfaceC6988n2, 0, 0, 35085);
                                str = strA;
                                ?? r112 = interfaceC6988n2;
                                r112.J();
                                r16 = r34;
                                r15 = r112;
                            }
                            M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                            r13 = r15;
                            if (dVar != null) {
                                Integer numValueOf6 = Integer.valueOf(iIntValue);
                                r15.P(1240289543);
                                boolean zO13 = r15.O(str);
                                if ((iIntValue2 & 112) == 32) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                zC = r15.C(dVar) | zO13 | z15 | r15.C(r16);
                                objA4 = r15.A();
                                if (zC) {
                                    C6677f0 c6677f7 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                    r15.t(c6677f7);
                                    objA4 = c6677f7;
                                } else {
                                    C6677f0 c6677f8 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                    r15.t(c6677f8);
                                    objA4 = c6677f8;
                                }
                                r15.J();
                                V.f(str, numValueOf6, (p308oi.p) objA4, r15);
                                r13 = r15;
                            }
                        }
                        str = strA;
                        r16 = r12;
                        r15 = r17;
                        M.c(C2062f1.f(aVar, ((p036bc.l) r15.y(Rb.n.f17008c)).f35823h), r15);
                        r13 = r15;
                        if (dVar != null) {
                            Integer numValueOf7 = Integer.valueOf(iIntValue);
                            r15.P(1240289543);
                            boolean zO14 = r15.O(str);
                            if ((iIntValue2 & 112) == 32) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            zC = r15.C(dVar) | zO14 | z15 | r15.C(r16);
                            objA4 = r15.A();
                            if (zC) {
                                C6677f0 c6677f9 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                r15.t(c6677f9);
                                objA4 = c6677f9;
                            } else {
                                C6677f0 c6677f10 = new C6677f0(str, iIntValue, r16, this.f48523d, null);
                                r15.t(c6677f10);
                                objA4 = c6677f10;
                            }
                            r15.J();
                            V.f(str, numValueOf7, (p308oi.p) objA4, r15);
                            r13 = r15;
                        }
                    }
                }
                r13.J();
                Unit unit6 = Unit.f62964a;
            }
        }
        return Unit.f62964a;
    }
}
