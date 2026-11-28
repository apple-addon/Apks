package com.apple.android.music.replayinapp;

import android.graphics.Bitmap;
import android.os.Bundle;
import bi.C10075n;
import bi.C10083v;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.replayinapp.EnumC14507a;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p089E1.C0953M;
import p195J3.C2495e;
import p212K.C3021j1;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C5883I4;
import p418U.InterfaceC6518d;
import p466W8.EnumC7426c;
import p568bc.C9927l;
import p731k8.C19789f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p930wa.C24562E0;
import p930wa.C24580N0;
import p930wa.C24604e0;
import p930wa.C24606f0;
import p930wa.C24608g0;
import p930wa.C24609h;
import p930wa.C24637v;
import p930wa.InterfaceC24556B0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14519l implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f49878a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC14508b f49879b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<String, String, Unit> f49880c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3932d f49881d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f49882e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f49883f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC24556B0 f49884g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24562E0 f49885h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21237p<EnumC14507a, Bundle, Unit> f49886j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21233l<ReplayRoomData, Unit> f49887k;

    public C14519l(ArrayList arrayList, InterfaceC14508b interfaceC14508b, InterfaceC21237p interfaceC21237p, C3932d c3932d, InterfaceC21238q interfaceC21238q, InterfaceC21238q interfaceC21238q2, InterfaceC24556B0 interfaceC24556B0, C24562E0 c24562e0, InterfaceC21237p interfaceC21237p2, InterfaceC21233l interfaceC21233l) {
        this.f49878a = arrayList;
        this.f49879b = interfaceC14508b;
        this.f49880c = interfaceC21237p;
        this.f49881d = c3932d;
        this.f49882e = interfaceC21238q;
        this.f49883f = interfaceC21238q2;
        this.f49884g = interfaceC24556B0;
        this.f49885h = c24562e0;
        this.f49886j = interfaceC21237p2;
        this.f49887k = interfaceC21233l;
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
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        Meta meta;
        Map<String, Relationship> views;
        final ?? r10;
        List listM14379m0;
        List list;
        ?? r13;
        InterfaceC24556B0 interfaceC24556B0;
        String strM3980a;
        boolean zEquals;
        C24562E0 c24562e0;
        final InterfaceC21237p<EnumC14507a, Bundle, Unit> interfaceC21237p;
        final ?? r11;
        final String href;
        MediaEntity mediaEntity;
        String type;
        boolean z11;
        boolean z12;
        EnumC7426c enumC7426c;
        int i10;
        boolean z13;
        boolean zMo31809O;
        Object objMo31795A;
        boolean z14;
        boolean zMo31809O2;
        Object objMo31795A2;
        boolean zMo31809O3;
        Object objMo31795A3;
        String str;
        List listM14379m1;
        List list2;
        ?? r14;
        ?? r12;
        Meta meta2;
        Comparison[] comparisonOrder;
        ?? r15;
        ?? r16;
        boolean z15;
        boolean zMo31797C;
        Object objMo31795A4;
        ?? r17;
        ArrayList arrayList;
        Iterator it;
        boolean z16;
        boolean zMo31809O4;
        Object objMo31795A5;
        Attributes attributes;
        String genreName;
        MediaEntity[] entities2;
        HighlightReelArtwork highlightReelArtwork;
        InterfaceC6518d items = interfaceC6518d;
        final int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final String str2 = (String) this.f49878a.get(iIntValue);
            int iHashCode = str2.hashCode();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f49883f;
            InterfaceC14508b interfaceC14508b = this.f49879b;
            final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q2 = this.f49882e;
            C3932d c3932d = this.f49881d;
            if (iHashCode != -1865828127) {
                if (iHashCode != 516576965) {
                    if (iHashCode == 1117905926 && str2.equals("minutes_listened")) {
                        interfaceC25604n2.mo31810P(-215767164);
                        interfaceC25604n2.mo31804J();
                        Unit unit = Unit.f64582a;
                    } else {
                        interfaceC25604n2.mo31810P(-212974312);
                        views = ((InterfaceC14508b.d) interfaceC14508b).f49860b.getViews();
                        if (views != null) {
                            r10 = (Relationship) views.get(str2);
                        } else {
                            r10 = r10;
                        }
                        if (r10 != 0 || (entities2 = r10.getEntities()) == null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = C10075n.m14379m0(entities2);
                        }
                        list = listM14379m0;
                        r13 = interfaceC25604n2;
                        if (list != null) {
                            r13 = interfaceC25604n2;
                            if (!list.isEmpty()) {
                                interfaceC24556B0 = this.f49884g;
                                strM3980a = C2495e.m3980a(interfaceC24556B0.getId(), "-", str2);
                                zEquals = str2.equals("top-genres");
                                c24562e0 = this.f49885h;
                                interfaceC21237p = this.f49886j;
                                if (zEquals) {
                                    interfaceC25604n2.mo31810P(-212798108);
                                    arrayList = new ArrayList();
                                    it = listM14379m0.iterator();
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
                                    int year = interfaceC24556B0.getYear();
                                    List<Bitmap> list3 = c24562e0.f83723a;
                                    interfaceC25604n2.mo31810P(1240079349);
                                    boolean zMo31797C2 = interfaceC25604n2.mo31797C(r10);
                                    if ((iIntValue2 & 112) == 32) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    zMo31809O4 = zMo31797C2 | z16 | interfaceC25604n2.mo31809O(interfaceC21237p);
                                    objMo31795A5 = interfaceC25604n2.mo31795A();
                                    if (zMo31809O4 || objMo31795A5 == c26305a) {
                                        objMo31795A5 = new InterfaceC21222a() { // from class: wa.Z
                                            @Override // p803oi.InterfaceC21222a
                                            public final Object invoke() {
                                                String title2;
                                                Bundle bundle = new Bundle();
                                                Relationship relationship3 = r10;
                                                if (relationship3 == null || (title2 = relationship3.getTitle()) == null) {
                                                    title2 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title2);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                interfaceC21237p.invoke(EnumC14507a.YearlyTopGenres, bundle);
                                                return Unit.f64582a;
                                            }
                                        };
                                        interfaceC25604n2.mo31830t(objMo31795A5);
                                    }
                                    interfaceC25604n2.mo31804J();
                                    r12 = r10;
                                    C24580N0.m30662b(year, 0, title, arrayList, list3, (InterfaceC21222a) objMo31795A5, interfaceC25604n2);
                                    interfaceC25604n2.mo31804J();
                                    iIntValue2 = iIntValue2;
                                    aVar = aVar;
                                    c3932d = c3932d;
                                    r17 = interfaceC25604n2;
                                } else {
                                    if (str2.equals("year-summary-comparison")) {
                                        interfaceC25604n2.mo31810P(-211592828);
                                        if (r10 != 0 || (meta2 = r10.getMeta()) == null || (comparisonOrder = meta2.getComparisonOrder()) == null) {
                                            listM14379m1 = null;
                                        } else {
                                            listM14379m1 = C10075n.m14379m0(comparisonOrder);
                                        }
                                        list2 = listM14379m1;
                                        if (list2 != null || list2.isEmpty()) {
                                            r14 = interfaceC25604n2;
                                        } else {
                                            String title2 = r10.getTitle();
                                            int year2 = interfaceC24556B0.getYear();
                                            List<Bitmap> list4 = c24562e0.f83723a;
                                            interfaceC25604n2.mo31810P(1240125034);
                                            int i11 = iIntValue2 & 112;
                                            boolean zMo31797C3 = interfaceC25604n2.mo31797C(r10) | (i11 == 32) | interfaceC25604n2.mo31809O(interfaceC21238q2);
                                            Object objMo31795A6 = interfaceC25604n2.mo31795A();
                                            if (zMo31797C3 || objMo31795A6 == c26305a) {
                                                objMo31795A6 = new InterfaceC21233l() { // from class: wa.a0
                                                    @Override // p803oi.InterfaceC21233l
                                                    public final Object invoke(Object obj) {
                                                        String title3;
                                                        MediaEntity entity = (MediaEntity) obj;
                                                        C19981l.m26525g(entity, "entity");
                                                        Bundle bundle = new Bundle();
                                                        Relationship relationship3 = r10;
                                                        if (relationship3 == null || (title3 = relationship3.getTitle()) == null) {
                                                            title3 = "";
                                                        }
                                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title3);
                                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                        interfaceC21238q2.invoke(0, C0354c.m568l(entity), bundle);
                                                        return Unit.f64582a;
                                                    }
                                                };
                                                interfaceC25604n2.mo31830t(objMo31795A6);
                                            }
                                            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A6;
                                            interfaceC25604n2.mo31804J();
                                            interfaceC25604n2.mo31810P(1240143018);
                                            boolean zMo31797C4 = (i11 == 32) | interfaceC25604n2.mo31797C(r10) | interfaceC25604n2.mo31809O(interfaceC21237p);
                                            Object objMo31795A7 = interfaceC25604n2.mo31795A();
                                            if (zMo31797C4 || objMo31795A7 == c26305a) {
                                                objMo31795A7 = new C3021j1(interfaceC21237p, (Relationship) r10, iIntValue);
                                                interfaceC25604n2.mo31830t(objMo31795A7);
                                            }
                                            interfaceC25604n2.mo31804J();
                                            C24637v.m30675d(title2, listM14379m1, listM14379m0, year2, list4, c24562e0.f83724b, interfaceC21233l, (InterfaceC21233l) objMo31795A7, interfaceC25604n2, 0);
                                            r14 = interfaceC25604n2;
                                        }
                                        r14.mo31804J();
                                        r12 = r10;
                                        r17 = r14;
                                    } else {
                                        iIntValue2 = iIntValue2;
                                        r11 = r10;
                                        aVar = aVar;
                                        c3932d = c3932d;
                                        interfaceC25604n2.mo31810P(-209531359);
                                        href = r11.getHref();
                                        mediaEntity = (MediaEntity) C10083v.m14448d0(listM14379m0);
                                        if (mediaEntity != null) {
                                            type = mediaEntity.getType();
                                        } else {
                                            type = null;
                                        }
                                        if (!C19981l.m26521c(type, Type.SONGS.getType()) || C19981l.m26521c(type, Type.SONG_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(type, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        String title3 = r11.getTitle();
                                        switch (str2.hashCode()) {
                                            case -1313771642:
                                                z12 = z11;
                                                if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25134a;
                                                }
                                                break;
                                            case -448024928:
                                                z12 = z11;
                                                if (!str2.equals("top-album-by-month")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25137b;
                                                }
                                                break;
                                            case -174341928:
                                                z12 = z11;
                                                if (!str2.equals("top-artist-by-month")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25137b;
                                                }
                                                break;
                                            case 254178921:
                                                z12 = z11;
                                                if (!str2.equals("top-playlists")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25137b;
                                                }
                                                break;
                                            case 764474398:
                                                z12 = z11;
                                                if (!str2.equals("top-songs-for-months")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25134a;
                                                }
                                                break;
                                            case 1173460170:
                                                z12 = z11;
                                                if (!str2.equals("top-song-by-month")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25134a;
                                                }
                                                break;
                                            case 1248171831:
                                                z12 = z11;
                                                if (!str2.equals("top-stations")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25137b;
                                                }
                                                break;
                                            case 1443874443:
                                                z12 = z11;
                                                if (!str2.equals("achieved-and-in-progress-milestones")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                }
                                                break;
                                            case 1482131860:
                                                z12 = z11;
                                                if (!str2.equals("top-artists")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                }
                                                break;
                                            case 1659122397:
                                                z12 = z11;
                                                if (!str2.equals("achieved-milestones")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                }
                                                break;
                                            case 1704312668:
                                                z12 = z11;
                                                if (!str2.equals("top-albums")) {
                                                    enumC7426c = EnumC7426c.f25140d;
                                                } else {
                                                    enumC7426c = EnumC7426c.f25137b;
                                                }
                                                break;
                                            default:
                                                z12 = z11;
                                                enumC7426c = EnumC7426c.f25140d;
                                                break;
                                        }
                                        EnumC7426c enumC7426c2 = enumC7426c;
                                        int iHashCode2 = str2.hashCode();
                                        int i12 = (iHashCode2 != -1313771642 ? str2.equals(BaseProfileEpoxyController.TOP_SONGS) : iHashCode2 == 764474398 ? str2.equals("top-songs-for-months") : iHashCode2 == 1173460170 && str2.equals("top-song-by-month")) ? 4 : 1;
                                        interfaceC25604n2.mo31810P(1240191027);
                                        boolean zMo31797C5 = interfaceC25604n2.mo31797C(interfaceC24556B0) | interfaceC25604n2.mo31797C(listM14379m0) | interfaceC25604n2.mo31809O(href) | interfaceC25604n2.mo31809O(str2);
                                        i10 = iIntValue2 & 112;
                                        if (i10 == 32) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        zMo31809O = zMo31797C5 | z13 | interfaceC25604n2.mo31809O(this.f49887k);
                                        objMo31795A = interfaceC25604n2.mo31795A();
                                        if (!zMo31809O || objMo31795A == c26305a) {
                                            final InterfaceC24556B0 interfaceC24556B1 = this.f49884g;
                                            final InterfaceC21233l<ReplayRoomData, Unit> interfaceC21233l2 = this.f49887k;
                                            final List list5 = listM14379m0;
                                            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: wa.b0
                                                @Override // p803oi.InterfaceC21222a
                                                public final Object invoke() {
                                                    EnumC14507a enumC14507aM18814c;
                                                    MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list5);
                                                    String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                    String str3 = href;
                                                    if (str3 != null && type2 != null) {
                                                        InterfaceC24556B0 interfaceC24556B2 = interfaceC24556B1;
                                                        if (interfaceC24556B2 instanceof C24595a) {
                                                            EnumC14507a.Companion.getClass();
                                                            enumC14507aM18814c = EnumC14507a.a.m18812a(type2);
                                                        } else if (interfaceC24556B2 instanceof C24619m) {
                                                            EnumC14507a.Companion.getClass();
                                                            enumC14507aM18814c = EnumC14507a.a.m18813b(type2);
                                                        } else {
                                                            EnumC14507a.Companion.getClass();
                                                            enumC14507aM18814c = EnumC14507a.a.m18814c(type2, false);
                                                        }
                                                        EnumC14507a enumC14507a = enumC14507aM18814c;
                                                        interfaceC21233l2.invoke(new ReplayRoomData(str2, str3, type2, interfaceC24556B2.getId(), enumC14507a, interfaceC24556B2.getYear(), interfaceC24556B2 instanceof C24619m ? Integer.valueOf(((C24619m) interfaceC24556B2).f83953f) : null, iIntValue));
                                                    }
                                                    return Unit.f64582a;
                                                }
                                            };
                                            iIntValue = iIntValue;
                                            listM14379m0 = list5;
                                            interfaceC25604n2.mo31830t(interfaceC21222a);
                                            objMo31795A = interfaceC21222a;
                                        } else {
                                            iIntValue = iIntValue;
                                        }
                                        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
                                        interfaceC25604n2.mo31804J();
                                        interfaceC25604n2.mo31810P(1240251771);
                                        boolean zMo31797C6 = interfaceC25604n2.mo31797C(r34);
                                        if (i10 == 32) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        zMo31809O2 = zMo31797C6 | z14 | interfaceC25604n2.mo31809O(interfaceC21238q2);
                                        objMo31795A2 = interfaceC25604n2.mo31795A();
                                        if (zMo31809O2 || objMo31795A2 == c26305a) {
                                            objMo31795A2 = new InterfaceC21238q() { // from class: wa.c0
                                                @Override // p803oi.InterfaceC21238q
                                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                    Integer num3 = (Integer) obj;
                                                    num3.intValue();
                                                    List entities3 = (List) obj2;
                                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                    C19981l.m26525g(entities3, "entities");
                                                    C19981l.m26525g(targetType, "targetType");
                                                    Bundle bundle = new Bundle();
                                                    String title4 = r11.getTitle();
                                                    if (title4 == null) {
                                                        title4 = "";
                                                    }
                                                    bundle.putString("KEY_RELATIONSHIP_TITLE", title4);
                                                    bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                    interfaceC21238q2.invoke(num3, entities3, bundle);
                                                    return Unit.f64582a;
                                                }
                                            };
                                            interfaceC25604n2.mo31830t(objMo31795A2);
                                        }
                                        InterfaceC21238q interfaceC21238q3 = (InterfaceC21238q) objMo31795A2;
                                        interfaceC25604n2.mo31804J();
                                        interfaceC25604n2.mo31810P(1240272768);
                                        zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC21238q);
                                        objMo31795A3 = interfaceC25604n2.mo31795A();
                                        if (zMo31809O3 || objMo31795A3 == c26305a) {
                                            objMo31795A3 = new InterfaceC21237p() { // from class: wa.d0
                                                @Override // p803oi.InterfaceC21237p
                                                public final Object invoke(Object obj, Object obj2) {
                                                    Integer num3 = (Integer) obj;
                                                    num3.intValue();
                                                    List entities3 = (List) obj2;
                                                    C19981l.m26525g(entities3, "entities");
                                                    interfaceC21238q.invoke(num3, entities3, null);
                                                    return Unit.f64582a;
                                                }
                                            };
                                            interfaceC25604n2.mo31830t(objMo31795A3);
                                        }
                                        interfaceC25604n2.mo31804J();
                                        c26305a = c26305a;
                                        C5883I4.m8336a(null, title3, null, listM14379m0, enumC7426c2, i12, z12, false, z12, strM3980a, null, interfaceC21222a2, interfaceC21238q3, (InterfaceC21237p) objMo31795A3, false, interfaceC25604n2, 0, 0, 35085);
                                        str = strM3980a;
                                        ?? r18 = interfaceC25604n2;
                                        r18.mo31804J();
                                        r16 = r34;
                                        r15 = r18;
                                    }
                                    C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                                    r13 = r15;
                                    if (c3932d != null) {
                                        Integer numValueOf = Integer.valueOf(iIntValue);
                                        r15.mo31810P(1240289543);
                                        boolean zMo31809O5 = r15.mo31809O(str);
                                        if ((iIntValue2 & 112) == 32) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        zMo31797C = r15.mo31797C(c3932d) | zMo31809O5 | z15 | r15.mo31797C(r16);
                                        objMo31795A4 = r15.mo31795A();
                                        if (zMo31797C || objMo31795A4 == c26305a) {
                                            C24606f0 c24606f0 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                            r15.mo31830t(c24606f0);
                                            objMo31795A4 = c24606f0;
                                        }
                                        r15.mo31804J();
                                        C25555V.m31753f(str, numValueOf, (InterfaceC21237p) objMo31795A4, r15);
                                        r13 = r15;
                                    }
                                }
                                str = strM3980a;
                                r16 = r12;
                                r15 = r17;
                                C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                                r13 = r15;
                                if (c3932d != null) {
                                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                                    r15.mo31810P(1240289543);
                                    boolean zMo31809O6 = r15.mo31809O(str);
                                    if ((iIntValue2 & 112) == 32) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    zMo31797C = r15.mo31797C(c3932d) | zMo31809O6 | z15 | r15.mo31797C(r16);
                                    objMo31795A4 = r15.mo31795A();
                                    if (zMo31797C) {
                                        C24606f0 c24606f1 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                        r15.mo31830t(c24606f1);
                                        objMo31795A4 = c24606f1;
                                    } else {
                                        C24606f0 c24606f2 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                        r15.mo31830t(c24606f2);
                                        objMo31795A4 = c24606f2;
                                    }
                                    r15.mo31804J();
                                    C25555V.m31753f(str, numValueOf2, (InterfaceC21237p) objMo31795A4, r15);
                                    r13 = r15;
                                }
                            }
                        }
                        r13.mo31804J();
                        Unit unit2 = Unit.f64582a;
                    }
                } else if (str2.equals("highlight_reel")) {
                    interfaceC25604n2.mo31810P(-217134543);
                    Meta meta3 = ((InterfaceC14508b.d) interfaceC14508b).f49860b.getMeta();
                    HighlightReel highlightReel = meta3 != null ? meta3.getHighlightReel() : null;
                    String url = highlightReel != null ? highlightReel.getUrl() : null;
                    if (highlightReel != null && url != null) {
                        String title4 = highlightReel.getTitle();
                        String ctaTitle = highlightReel.getCtaTitle();
                        Map<String, HighlightReelArtwork> artwork = highlightReel.getArtwork();
                        C24609h.m30665a(null, title4, ctaTitle, url, (artwork == null || (highlightReelArtwork = artwork.get(HighlightReelArtwork.MOBILE_FLAVOR)) == null) ? null : highlightReelArtwork.getUrl(), this.f49880c, interfaceC25604n2, 0);
                        String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.replay_highlight_reel_target_id);
                        interfaceC25604n2.mo31810P(1239949160);
                        boolean zMo31809O7 = interfaceC25604n2.mo31809O(strM6520s) | interfaceC25604n2.mo31809O(title4) | interfaceC25604n2.mo31797C(c3932d);
                        Object objMo31795A8 = interfaceC25604n2.mo31795A();
                        if (zMo31809O7 || objMo31795A8 == c26305a) {
                            objMo31795A8 = new C24604e0(strM6520s, title4, c3932d, null);
                            interfaceC25604n2.mo31830t(objMo31795A8);
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31754g(strM6520s, (InterfaceC21237p) objMo31795A8, interfaceC25604n2);
                    }
                    interfaceC25604n2.mo31804J();
                    Unit unit3 = Unit.f64582a;
                } else {
                    interfaceC25604n2.mo31810P(-212974312);
                    views = ((InterfaceC14508b.d) interfaceC14508b).f49860b.getViews();
                    if (views != null) {
                        r10 = (Relationship) views.get(str2);
                    } else {
                        r10 = r10;
                    }
                    if (r10 != 0) {
                        listM14379m0 = null;
                    } else {
                        listM14379m0 = null;
                    }
                    list = listM14379m0;
                    r13 = interfaceC25604n2;
                    if (list != null) {
                        r13 = interfaceC25604n2;
                        if (!list.isEmpty()) {
                            interfaceC24556B0 = this.f49884g;
                            strM3980a = C2495e.m3980a(interfaceC24556B0.getId(), "-", str2);
                            zEquals = str2.equals("top-genres");
                            c24562e0 = this.f49885h;
                            interfaceC21237p = this.f49886j;
                            if (zEquals) {
                                interfaceC25604n2.mo31810P(-212798108);
                                arrayList = new ArrayList();
                                it = listM14379m0.iterator();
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
                                int year3 = interfaceC24556B0.getYear();
                                List<Bitmap> list6 = c24562e0.f83723a;
                                interfaceC25604n2.mo31810P(1240079349);
                                boolean zMo31797C7 = interfaceC25604n2.mo31797C(r10);
                                if ((iIntValue2 & 112) == 32) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                zMo31809O4 = zMo31797C7 | z16 | interfaceC25604n2.mo31809O(interfaceC21237p);
                                objMo31795A5 = interfaceC25604n2.mo31795A();
                                if (zMo31809O4) {
                                    objMo31795A5 = new InterfaceC21222a() { // from class: wa.Z
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            String title6;
                                            Bundle bundle = new Bundle();
                                            Relationship relationship3 = r10;
                                            if (relationship3 == null || (title6 = relationship3.getTitle()) == null) {
                                                title6 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title6);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            interfaceC21237p.invoke(EnumC14507a.YearlyTopGenres, bundle);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A5);
                                } else {
                                    objMo31795A5 = new InterfaceC21222a() { // from class: wa.Z
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            String title6;
                                            Bundle bundle = new Bundle();
                                            Relationship relationship3 = r10;
                                            if (relationship3 == null || (title6 = relationship3.getTitle()) == null) {
                                                title6 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title6);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            interfaceC21237p.invoke(EnumC14507a.YearlyTopGenres, bundle);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A5);
                                }
                                interfaceC25604n2.mo31804J();
                                r12 = r10;
                                C24580N0.m30662b(year3, 0, title5, arrayList, list6, (InterfaceC21222a) objMo31795A5, interfaceC25604n2);
                                interfaceC25604n2.mo31804J();
                                iIntValue2 = iIntValue2;
                                aVar = aVar;
                                c3932d = c3932d;
                                r17 = interfaceC25604n2;
                            } else {
                                if (str2.equals("year-summary-comparison")) {
                                    interfaceC25604n2.mo31810P(-211592828);
                                    if (r10 != 0) {
                                        listM14379m1 = null;
                                    } else {
                                        listM14379m1 = null;
                                    }
                                    list2 = listM14379m1;
                                    if (list2 != null) {
                                        r14 = interfaceC25604n2;
                                    } else {
                                        r14 = interfaceC25604n2;
                                    }
                                    r14.mo31804J();
                                    r12 = r10;
                                    r17 = r14;
                                } else {
                                    iIntValue2 = iIntValue2;
                                    r11 = r10;
                                    aVar = aVar;
                                    c3932d = c3932d;
                                    interfaceC25604n2.mo31810P(-209531359);
                                    href = r11.getHref();
                                    mediaEntity = (MediaEntity) C10083v.m14448d0(listM14379m0);
                                    if (mediaEntity != null) {
                                        type = mediaEntity.getType();
                                    } else {
                                        type = null;
                                    }
                                    if (C19981l.m26521c(type, Type.SONGS.getType())) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    String title6 = r11.getTitle();
                                    switch (str2.hashCode()) {
                                        case -1313771642:
                                            z12 = z11;
                                            if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                                enumC7426c = EnumC7426c.f25134a;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case -448024928:
                                            z12 = z11;
                                            if (!str2.equals("top-album-by-month")) {
                                                enumC7426c = EnumC7426c.f25137b;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case -174341928:
                                            z12 = z11;
                                            if (!str2.equals("top-artist-by-month")) {
                                                enumC7426c = EnumC7426c.f25137b;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 254178921:
                                            z12 = z11;
                                            if (!str2.equals("top-playlists")) {
                                                enumC7426c = EnumC7426c.f25137b;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 764474398:
                                            z12 = z11;
                                            if (!str2.equals("top-songs-for-months")) {
                                                enumC7426c = EnumC7426c.f25134a;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1173460170:
                                            z12 = z11;
                                            if (!str2.equals("top-song-by-month")) {
                                                enumC7426c = EnumC7426c.f25134a;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1248171831:
                                            z12 = z11;
                                            if (!str2.equals("top-stations")) {
                                                enumC7426c = EnumC7426c.f25137b;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1443874443:
                                            z12 = z11;
                                            if (!str2.equals("achieved-and-in-progress-milestones")) {
                                                enumC7426c = EnumC7426c.f25140d;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1482131860:
                                            z12 = z11;
                                            if (!str2.equals("top-artists")) {
                                                enumC7426c = EnumC7426c.f25140d;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1659122397:
                                            z12 = z11;
                                            if (!str2.equals("achieved-milestones")) {
                                                enumC7426c = EnumC7426c.f25140d;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        case 1704312668:
                                            z12 = z11;
                                            if (!str2.equals("top-albums")) {
                                                enumC7426c = EnumC7426c.f25137b;
                                            } else {
                                                enumC7426c = EnumC7426c.f25140d;
                                            }
                                            break;
                                        default:
                                            z12 = z11;
                                            enumC7426c = EnumC7426c.f25140d;
                                            break;
                                    }
                                    EnumC7426c enumC7426c3 = enumC7426c;
                                    int iHashCode3 = str2.hashCode();
                                    if (iHashCode3 != -1313771642) {
                                    }
                                    interfaceC25604n2.mo31810P(1240191027);
                                    boolean zMo31797C8 = interfaceC25604n2.mo31797C(interfaceC24556B0) | interfaceC25604n2.mo31797C(listM14379m0) | interfaceC25604n2.mo31809O(href) | interfaceC25604n2.mo31809O(str2);
                                    i10 = iIntValue2 & 112;
                                    if (i10 == 32) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    zMo31809O = zMo31797C8 | z13 | interfaceC25604n2.mo31809O(this.f49887k);
                                    objMo31795A = interfaceC25604n2.mo31795A();
                                    if (zMo31809O) {
                                        final InterfaceC24556B0 interfaceC24556B2 = this.f49884g;
                                        final InterfaceC21233l interfaceC21233l3 = this.f49887k;
                                        final List list7 = listM14379m0;
                                        InterfaceC21222a interfaceC21222a3 = new InterfaceC21222a() { // from class: wa.b0
                                            @Override // p803oi.InterfaceC21222a
                                            public final Object invoke() {
                                                EnumC14507a enumC14507aM18814c;
                                                MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list7);
                                                String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                String str3 = href;
                                                if (str3 != null && type2 != null) {
                                                    InterfaceC24556B0 interfaceC24556B3 = interfaceC24556B2;
                                                    if (interfaceC24556B3 instanceof C24595a) {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18812a(type2);
                                                    } else if (interfaceC24556B3 instanceof C24619m) {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18813b(type2);
                                                    } else {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18814c(type2, false);
                                                    }
                                                    EnumC14507a enumC14507a = enumC14507aM18814c;
                                                    interfaceC21233l3.invoke(new ReplayRoomData(str2, str3, type2, interfaceC24556B3.getId(), enumC14507a, interfaceC24556B3.getYear(), interfaceC24556B3 instanceof C24619m ? Integer.valueOf(((C24619m) interfaceC24556B3).f83953f) : null, iIntValue));
                                                }
                                                return Unit.f64582a;
                                            }
                                        };
                                        iIntValue = iIntValue;
                                        listM14379m0 = list7;
                                        interfaceC25604n2.mo31830t(interfaceC21222a3);
                                        objMo31795A = interfaceC21222a3;
                                    } else {
                                        final InterfaceC24556B0 interfaceC24556B3 = this.f49884g;
                                        final InterfaceC21233l interfaceC21233l4 = this.f49887k;
                                        final List list8 = listM14379m0;
                                        InterfaceC21222a interfaceC21222a4 = new InterfaceC21222a() { // from class: wa.b0
                                            @Override // p803oi.InterfaceC21222a
                                            public final Object invoke() {
                                                EnumC14507a enumC14507aM18814c;
                                                MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list8);
                                                String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                                String str3 = href;
                                                if (str3 != null && type2 != null) {
                                                    InterfaceC24556B0 interfaceC24556B4 = interfaceC24556B3;
                                                    if (interfaceC24556B4 instanceof C24595a) {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18812a(type2);
                                                    } else if (interfaceC24556B4 instanceof C24619m) {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18813b(type2);
                                                    } else {
                                                        EnumC14507a.Companion.getClass();
                                                        enumC14507aM18814c = EnumC14507a.a.m18814c(type2, false);
                                                    }
                                                    EnumC14507a enumC14507a = enumC14507aM18814c;
                                                    interfaceC21233l4.invoke(new ReplayRoomData(str2, str3, type2, interfaceC24556B4.getId(), enumC14507a, interfaceC24556B4.getYear(), interfaceC24556B4 instanceof C24619m ? Integer.valueOf(((C24619m) interfaceC24556B4).f83953f) : null, iIntValue));
                                                }
                                                return Unit.f64582a;
                                            }
                                        };
                                        iIntValue = iIntValue;
                                        listM14379m0 = list8;
                                        interfaceC25604n2.mo31830t(interfaceC21222a4);
                                        objMo31795A = interfaceC21222a4;
                                    }
                                    InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A;
                                    interfaceC25604n2.mo31804J();
                                    interfaceC25604n2.mo31810P(1240251771);
                                    boolean zMo31797C9 = interfaceC25604n2.mo31797C(r34);
                                    if (i10 == 32) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    zMo31809O2 = zMo31797C9 | z14 | interfaceC25604n2.mo31809O(interfaceC21238q2);
                                    objMo31795A2 = interfaceC25604n2.mo31795A();
                                    if (zMo31809O2) {
                                        objMo31795A2 = new InterfaceC21238q() { // from class: wa.c0
                                            @Override // p803oi.InterfaceC21238q
                                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                C19981l.m26525g(entities3, "entities");
                                                C19981l.m26525g(targetType, "targetType");
                                                Bundle bundle = new Bundle();
                                                String title7 = r11.getTitle();
                                                if (title7 == null) {
                                                    title7 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                interfaceC21238q2.invoke(num3, entities3, bundle);
                                                return Unit.f64582a;
                                            }
                                        };
                                        interfaceC25604n2.mo31830t(objMo31795A2);
                                    } else {
                                        objMo31795A2 = new InterfaceC21238q() { // from class: wa.c0
                                            @Override // p803oi.InterfaceC21238q
                                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                                C19981l.m26525g(entities3, "entities");
                                                C19981l.m26525g(targetType, "targetType");
                                                Bundle bundle = new Bundle();
                                                String title7 = r11.getTitle();
                                                if (title7 == null) {
                                                    title7 = "";
                                                }
                                                bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                                bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                                interfaceC21238q2.invoke(num3, entities3, bundle);
                                                return Unit.f64582a;
                                            }
                                        };
                                        interfaceC25604n2.mo31830t(objMo31795A2);
                                    }
                                    InterfaceC21238q interfaceC21238q4 = (InterfaceC21238q) objMo31795A2;
                                    interfaceC25604n2.mo31804J();
                                    interfaceC25604n2.mo31810P(1240272768);
                                    zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC21238q);
                                    objMo31795A3 = interfaceC25604n2.mo31795A();
                                    if (zMo31809O3) {
                                        objMo31795A3 = new InterfaceC21237p() { // from class: wa.d0
                                            @Override // p803oi.InterfaceC21237p
                                            public final Object invoke(Object obj, Object obj2) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                C19981l.m26525g(entities3, "entities");
                                                interfaceC21238q.invoke(num3, entities3, null);
                                                return Unit.f64582a;
                                            }
                                        };
                                        interfaceC25604n2.mo31830t(objMo31795A3);
                                    } else {
                                        objMo31795A3 = new InterfaceC21237p() { // from class: wa.d0
                                            @Override // p803oi.InterfaceC21237p
                                            public final Object invoke(Object obj, Object obj2) {
                                                Integer num3 = (Integer) obj;
                                                num3.intValue();
                                                List entities3 = (List) obj2;
                                                C19981l.m26525g(entities3, "entities");
                                                interfaceC21238q.invoke(num3, entities3, null);
                                                return Unit.f64582a;
                                            }
                                        };
                                        interfaceC25604n2.mo31830t(objMo31795A3);
                                    }
                                    interfaceC25604n2.mo31804J();
                                    c26305a = c26305a;
                                    C5883I4.m8336a(null, title6, null, listM14379m0, enumC7426c3, i12, z12, false, z12, strM3980a, null, interfaceC21222a5, interfaceC21238q4, (InterfaceC21237p) objMo31795A3, false, interfaceC25604n2, 0, 0, 35085);
                                    str = strM3980a;
                                    ?? r19 = interfaceC25604n2;
                                    r19.mo31804J();
                                    r16 = r34;
                                    r15 = r19;
                                }
                                C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                                r13 = r15;
                                if (c3932d != null) {
                                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                                    r15.mo31810P(1240289543);
                                    boolean zMo31809O8 = r15.mo31809O(str);
                                    if ((iIntValue2 & 112) == 32) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    zMo31797C = r15.mo31797C(c3932d) | zMo31809O8 | z15 | r15.mo31797C(r16);
                                    objMo31795A4 = r15.mo31795A();
                                    if (zMo31797C) {
                                        C24606f0 c24606f3 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                        r15.mo31830t(c24606f3);
                                        objMo31795A4 = c24606f3;
                                    } else {
                                        C24606f0 c24606f4 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                        r15.mo31830t(c24606f4);
                                        objMo31795A4 = c24606f4;
                                    }
                                    r15.mo31804J();
                                    C25555V.m31753f(str, numValueOf3, (InterfaceC21237p) objMo31795A4, r15);
                                    r13 = r15;
                                }
                            }
                            str = strM3980a;
                            r16 = r12;
                            r15 = r17;
                            C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                            r13 = r15;
                            if (c3932d != null) {
                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                r15.mo31810P(1240289543);
                                boolean zMo31809O9 = r15.mo31809O(str);
                                if ((iIntValue2 & 112) == 32) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                zMo31797C = r15.mo31797C(c3932d) | zMo31809O9 | z15 | r15.mo31797C(r16);
                                objMo31795A4 = r15.mo31795A();
                                if (zMo31797C) {
                                    C24606f0 c24606f5 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                    r15.mo31830t(c24606f5);
                                    objMo31795A4 = c24606f5;
                                } else {
                                    C24606f0 c24606f6 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                    r15.mo31830t(c24606f6);
                                    objMo31795A4 = c24606f6;
                                }
                                r15.mo31804J();
                                C25555V.m31753f(str, numValueOf4, (InterfaceC21237p) objMo31795A4, r15);
                                r13 = r15;
                            }
                        }
                    }
                    r13.mo31804J();
                    Unit unit4 = Unit.f64582a;
                }
            } else if (str2.equals("playlists")) {
                int i13 = iIntValue2;
                interfaceC25604n2.mo31810P(-215380191);
                InterfaceC14508b.d dVar = (InterfaceC14508b.d) interfaceC14508b;
                Map<String, Relationship> relationships = dVar.f49860b.getRelationships();
                final String title7 = (relationships == null || (relationship2 = relationships.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) == null || (meta = relationship2.getMeta()) == null) ? null : meta.getTitle();
                Map<String, Relationship> relationships2 = dVar.f49860b.getRelationships();
                List listM14379m2 = (relationships2 == null || (relationship = relationships2.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
                List list9 = listM14379m2;
                ?? r110 = interfaceC25604n2;
                if (list9 != null) {
                    r110 = interfaceC25604n2;
                    if (!list9.isEmpty()) {
                        EnumC7426c enumC7426c4 = EnumC7426c.full;
                        interfaceC25604n2.mo31810P(1240001206);
                        int i14 = i13 & 112;
                        boolean zMo31809O10 = interfaceC25604n2.mo31809O(title7) | (i14 == 32) | interfaceC25604n2.mo31809O(interfaceC21238q2);
                        Object objMo31795A9 = interfaceC25604n2.mo31795A();
                        if (zMo31809O10 || objMo31795A9 == c26305a) {
                            objMo31795A9 = new InterfaceC21238q() { // from class: wa.Y
                                @Override // p803oi.InterfaceC21238q
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Integer num3 = (Integer) obj;
                                    num3.intValue();
                                    List entities3 = (List) obj2;
                                    ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                    C19981l.m26525g(entities3, "entities");
                                    C19981l.m26525g(targetType, "targetType");
                                    Bundle bundle = new Bundle();
                                    bundle.putString("KEY_RELATIONSHIP_TITLE", title7);
                                    bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                    bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                    interfaceC21238q2.invoke(num3, entities3, bundle);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A9);
                        }
                        InterfaceC21238q interfaceC21238q5 = (InterfaceC21238q) objMo31795A9;
                        interfaceC25604n2.mo31804J();
                        interfaceC25604n2.mo31810P(1240019792);
                        boolean zMo31809O11 = interfaceC25604n2.mo31809O(interfaceC21238q);
                        Object objMo31795A10 = interfaceC25604n2.mo31795A();
                        if (zMo31809O11 || objMo31795A10 == c26305a) {
                            z10 = true;
                            objMo31795A10 = new C19789f(interfaceC21238q, 1);
                            interfaceC25604n2.mo31830t(objMo31795A10);
                        } else {
                            z10 = true;
                        }
                        interfaceC25604n2.mo31804J();
                        C5883I4.m8336a(null, title7, null, listM14379m2, enumC7426c4, 0, false, false, false, "seeAll", null, null, interfaceC21238q5, (InterfaceC21237p) objMo31795A10, false, interfaceC25604n2, 196608, 6, 39885);
                        ?? r111 = interfaceC25604n2;
                        C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(r111, R.dimen.super_hero_margin_bottom)), r111);
                        Integer numValueOf5 = Integer.valueOf(iIntValue);
                        r111.mo31810P(1240031296);
                        boolean zMo31809O12 = (i14 == 32 ? z10 : false) | r111.mo31809O(title7) | r111.mo31797C(c3932d);
                        Object objMo31795A11 = r111.mo31795A();
                        if (zMo31809O12 || objMo31795A11 == c26305a) {
                            objMo31795A11 = new C24608g0(iIntValue, title7, c3932d, null);
                            r111.mo31830t(objMo31795A11);
                        }
                        r111.mo31804J();
                        C25555V.m31754g(numValueOf5, (InterfaceC21237p) objMo31795A11, r111);
                        r110 = r111;
                    }
                }
                r110.mo31804J();
                Unit unit5 = Unit.f64582a;
            } else {
                interfaceC25604n2.mo31810P(-212974312);
                views = ((InterfaceC14508b.d) interfaceC14508b).f49860b.getViews();
                if (views != null) {
                    r10 = (Relationship) views.get(str2);
                } else {
                    r10 = r10;
                }
                if (r10 != 0) {
                    listM14379m0 = null;
                } else {
                    listM14379m0 = null;
                }
                list = listM14379m0;
                r13 = interfaceC25604n2;
                if (list != null) {
                    r13 = interfaceC25604n2;
                    if (!list.isEmpty()) {
                        interfaceC24556B0 = this.f49884g;
                        strM3980a = C2495e.m3980a(interfaceC24556B0.getId(), "-", str2);
                        zEquals = str2.equals("top-genres");
                        c24562e0 = this.f49885h;
                        interfaceC21237p = this.f49886j;
                        if (zEquals) {
                            interfaceC25604n2.mo31810P(-212798108);
                            arrayList = new ArrayList();
                            it = listM14379m0.iterator();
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
                            int year4 = interfaceC24556B0.getYear();
                            List<Bitmap> list10 = c24562e0.f83723a;
                            interfaceC25604n2.mo31810P(1240079349);
                            boolean zMo31797C10 = interfaceC25604n2.mo31797C(r10);
                            if ((iIntValue2 & 112) == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zMo31809O4 = zMo31797C10 | z16 | interfaceC25604n2.mo31809O(interfaceC21237p);
                            objMo31795A5 = interfaceC25604n2.mo31795A();
                            if (zMo31809O4) {
                                objMo31795A5 = new InterfaceC21222a() { // from class: wa.Z
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        String title9;
                                        Bundle bundle = new Bundle();
                                        Relationship relationship3 = r10;
                                        if (relationship3 == null || (title9 = relationship3.getTitle()) == null) {
                                            title9 = "";
                                        }
                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title9);
                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                        interfaceC21237p.invoke(EnumC14507a.YearlyTopGenres, bundle);
                                        return Unit.f64582a;
                                    }
                                };
                                interfaceC25604n2.mo31830t(objMo31795A5);
                            } else {
                                objMo31795A5 = new InterfaceC21222a() { // from class: wa.Z
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        String title9;
                                        Bundle bundle = new Bundle();
                                        Relationship relationship3 = r10;
                                        if (relationship3 == null || (title9 = relationship3.getTitle()) == null) {
                                            title9 = "";
                                        }
                                        bundle.putString("KEY_RELATIONSHIP_TITLE", title9);
                                        bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                        interfaceC21237p.invoke(EnumC14507a.YearlyTopGenres, bundle);
                                        return Unit.f64582a;
                                    }
                                };
                                interfaceC25604n2.mo31830t(objMo31795A5);
                            }
                            interfaceC25604n2.mo31804J();
                            r12 = r10;
                            C24580N0.m30662b(year4, 0, title8, arrayList, list10, (InterfaceC21222a) objMo31795A5, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                            iIntValue2 = iIntValue2;
                            aVar = aVar;
                            c3932d = c3932d;
                            r17 = interfaceC25604n2;
                        } else {
                            if (str2.equals("year-summary-comparison")) {
                                interfaceC25604n2.mo31810P(-211592828);
                                if (r10 != 0) {
                                    listM14379m1 = null;
                                } else {
                                    listM14379m1 = null;
                                }
                                list2 = listM14379m1;
                                if (list2 != null) {
                                    r14 = interfaceC25604n2;
                                } else {
                                    r14 = interfaceC25604n2;
                                }
                                r14.mo31804J();
                                r12 = r10;
                                r17 = r14;
                            } else {
                                iIntValue2 = iIntValue2;
                                r11 = r10;
                                aVar = aVar;
                                c3932d = c3932d;
                                interfaceC25604n2.mo31810P(-209531359);
                                href = r11.getHref();
                                mediaEntity = (MediaEntity) C10083v.m14448d0(listM14379m0);
                                if (mediaEntity != null) {
                                    type = mediaEntity.getType();
                                } else {
                                    type = null;
                                }
                                if (C19981l.m26521c(type, Type.SONGS.getType())) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                String title9 = r11.getTitle();
                                switch (str2.hashCode()) {
                                    case -1313771642:
                                        z12 = z11;
                                        if (!str2.equals(BaseProfileEpoxyController.TOP_SONGS)) {
                                            enumC7426c = EnumC7426c.f25134a;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case -448024928:
                                        z12 = z11;
                                        if (!str2.equals("top-album-by-month")) {
                                            enumC7426c = EnumC7426c.f25137b;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case -174341928:
                                        z12 = z11;
                                        if (!str2.equals("top-artist-by-month")) {
                                            enumC7426c = EnumC7426c.f25137b;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 254178921:
                                        z12 = z11;
                                        if (!str2.equals("top-playlists")) {
                                            enumC7426c = EnumC7426c.f25137b;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 764474398:
                                        z12 = z11;
                                        if (!str2.equals("top-songs-for-months")) {
                                            enumC7426c = EnumC7426c.f25134a;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1173460170:
                                        z12 = z11;
                                        if (!str2.equals("top-song-by-month")) {
                                            enumC7426c = EnumC7426c.f25134a;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1248171831:
                                        z12 = z11;
                                        if (!str2.equals("top-stations")) {
                                            enumC7426c = EnumC7426c.f25137b;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1443874443:
                                        z12 = z11;
                                        if (!str2.equals("achieved-and-in-progress-milestones")) {
                                            enumC7426c = EnumC7426c.f25140d;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1482131860:
                                        z12 = z11;
                                        if (!str2.equals("top-artists")) {
                                            enumC7426c = EnumC7426c.f25140d;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1659122397:
                                        z12 = z11;
                                        if (!str2.equals("achieved-milestones")) {
                                            enumC7426c = EnumC7426c.f25140d;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    case 1704312668:
                                        z12 = z11;
                                        if (!str2.equals("top-albums")) {
                                            enumC7426c = EnumC7426c.f25137b;
                                        } else {
                                            enumC7426c = EnumC7426c.f25140d;
                                        }
                                        break;
                                    default:
                                        z12 = z11;
                                        enumC7426c = EnumC7426c.f25140d;
                                        break;
                                }
                                EnumC7426c enumC7426c5 = enumC7426c;
                                int iHashCode4 = str2.hashCode();
                                if (iHashCode4 != -1313771642) {
                                }
                                interfaceC25604n2.mo31810P(1240191027);
                                boolean zMo31797C11 = interfaceC25604n2.mo31797C(interfaceC24556B0) | interfaceC25604n2.mo31797C(listM14379m0) | interfaceC25604n2.mo31809O(href) | interfaceC25604n2.mo31809O(str2);
                                i10 = iIntValue2 & 112;
                                if (i10 == 32) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                zMo31809O = zMo31797C11 | z13 | interfaceC25604n2.mo31809O(this.f49887k);
                                objMo31795A = interfaceC25604n2.mo31795A();
                                if (zMo31809O) {
                                    final InterfaceC24556B0 interfaceC24556B4 = this.f49884g;
                                    final InterfaceC21233l interfaceC21233l5 = this.f49887k;
                                    final List list11 = listM14379m0;
                                    InterfaceC21222a interfaceC21222a6 = new InterfaceC21222a() { // from class: wa.b0
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            EnumC14507a enumC14507aM18814c;
                                            MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list11);
                                            String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                            String str3 = href;
                                            if (str3 != null && type2 != null) {
                                                InterfaceC24556B0 interfaceC24556B5 = interfaceC24556B4;
                                                if (interfaceC24556B5 instanceof C24595a) {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18812a(type2);
                                                } else if (interfaceC24556B5 instanceof C24619m) {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18813b(type2);
                                                } else {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18814c(type2, false);
                                                }
                                                EnumC14507a enumC14507a = enumC14507aM18814c;
                                                interfaceC21233l5.invoke(new ReplayRoomData(str2, str3, type2, interfaceC24556B5.getId(), enumC14507a, interfaceC24556B5.getYear(), interfaceC24556B5 instanceof C24619m ? Integer.valueOf(((C24619m) interfaceC24556B5).f83953f) : null, iIntValue));
                                            }
                                            return Unit.f64582a;
                                        }
                                    };
                                    iIntValue = iIntValue;
                                    listM14379m0 = list11;
                                    interfaceC25604n2.mo31830t(interfaceC21222a6);
                                    objMo31795A = interfaceC21222a6;
                                } else {
                                    final InterfaceC24556B0 interfaceC24556B5 = this.f49884g;
                                    final InterfaceC21233l interfaceC21233l6 = this.f49887k;
                                    final List list12 = listM14379m0;
                                    InterfaceC21222a interfaceC21222a7 = new InterfaceC21222a() { // from class: wa.b0
                                        @Override // p803oi.InterfaceC21222a
                                        public final Object invoke() {
                                            EnumC14507a enumC14507aM18814c;
                                            MediaEntity mediaEntity2 = (MediaEntity) C10083v.m14448d0(list12);
                                            String type2 = mediaEntity2 != null ? mediaEntity2.getType() : null;
                                            String str3 = href;
                                            if (str3 != null && type2 != null) {
                                                InterfaceC24556B0 interfaceC24556B6 = interfaceC24556B5;
                                                if (interfaceC24556B6 instanceof C24595a) {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18812a(type2);
                                                } else if (interfaceC24556B6 instanceof C24619m) {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18813b(type2);
                                                } else {
                                                    EnumC14507a.Companion.getClass();
                                                    enumC14507aM18814c = EnumC14507a.a.m18814c(type2, false);
                                                }
                                                EnumC14507a enumC14507a = enumC14507aM18814c;
                                                interfaceC21233l6.invoke(new ReplayRoomData(str2, str3, type2, interfaceC24556B6.getId(), enumC14507a, interfaceC24556B6.getYear(), interfaceC24556B6 instanceof C24619m ? Integer.valueOf(((C24619m) interfaceC24556B6).f83953f) : null, iIntValue));
                                            }
                                            return Unit.f64582a;
                                        }
                                    };
                                    iIntValue = iIntValue;
                                    listM14379m0 = list12;
                                    interfaceC25604n2.mo31830t(interfaceC21222a7);
                                    objMo31795A = interfaceC21222a7;
                                }
                                InterfaceC21222a interfaceC21222a8 = (InterfaceC21222a) objMo31795A;
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31810P(1240251771);
                                boolean zMo31797C12 = interfaceC25604n2.mo31797C(r34);
                                if (i10 == 32) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                zMo31809O2 = zMo31797C12 | z14 | interfaceC25604n2.mo31809O(interfaceC21238q2);
                                objMo31795A2 = interfaceC25604n2.mo31795A();
                                if (zMo31809O2) {
                                    objMo31795A2 = new InterfaceC21238q() { // from class: wa.c0
                                        @Override // p803oi.InterfaceC21238q
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                            C19981l.m26525g(entities3, "entities");
                                            C19981l.m26525g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            String title10 = r11.getTitle();
                                            if (title10 == null) {
                                                title10 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title10);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            interfaceC21238q2.invoke(num3, entities3, bundle);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A2);
                                } else {
                                    objMo31795A2 = new InterfaceC21238q() { // from class: wa.c0
                                        @Override // p803oi.InterfaceC21238q
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                                            C19981l.m26525g(entities3, "entities");
                                            C19981l.m26525g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            String title10 = r11.getTitle();
                                            if (title10 == null) {
                                                title10 = "";
                                            }
                                            bundle.putString("KEY_RELATIONSHIP_TITLE", title10);
                                            bundle.putInt("KEY_SHELF_INDEX", iIntValue);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            interfaceC21238q2.invoke(num3, entities3, bundle);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A2);
                                }
                                InterfaceC21238q interfaceC21238q6 = (InterfaceC21238q) objMo31795A2;
                                interfaceC25604n2.mo31804J();
                                interfaceC25604n2.mo31810P(1240272768);
                                zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC21238q);
                                objMo31795A3 = interfaceC25604n2.mo31795A();
                                if (zMo31809O3) {
                                    objMo31795A3 = new InterfaceC21237p() { // from class: wa.d0
                                        @Override // p803oi.InterfaceC21237p
                                        public final Object invoke(Object obj, Object obj2) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            C19981l.m26525g(entities3, "entities");
                                            interfaceC21238q.invoke(num3, entities3, null);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A3);
                                } else {
                                    objMo31795A3 = new InterfaceC21237p() { // from class: wa.d0
                                        @Override // p803oi.InterfaceC21237p
                                        public final Object invoke(Object obj, Object obj2) {
                                            Integer num3 = (Integer) obj;
                                            num3.intValue();
                                            List entities3 = (List) obj2;
                                            C19981l.m26525g(entities3, "entities");
                                            interfaceC21238q.invoke(num3, entities3, null);
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A3);
                                }
                                interfaceC25604n2.mo31804J();
                                c26305a = c26305a;
                                C5883I4.m8336a(null, title9, null, listM14379m0, enumC7426c5, i12, z12, false, z12, strM3980a, null, interfaceC21222a8, interfaceC21238q6, (InterfaceC21237p) objMo31795A3, false, interfaceC25604n2, 0, 0, 35085);
                                str = strM3980a;
                                ?? r112 = interfaceC25604n2;
                                r112.mo31804J();
                                r16 = r34;
                                r15 = r112;
                            }
                            C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                            r13 = r15;
                            if (c3932d != null) {
                                Integer numValueOf6 = Integer.valueOf(iIntValue);
                                r15.mo31810P(1240289543);
                                boolean zMo31809O13 = r15.mo31809O(str);
                                if ((iIntValue2 & 112) == 32) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                zMo31797C = r15.mo31797C(c3932d) | zMo31809O13 | z15 | r15.mo31797C(r16);
                                objMo31795A4 = r15.mo31795A();
                                if (zMo31797C) {
                                    C24606f0 c24606f7 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                    r15.mo31830t(c24606f7);
                                    objMo31795A4 = c24606f7;
                                } else {
                                    C24606f0 c24606f8 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                    r15.mo31830t(c24606f8);
                                    objMo31795A4 = c24606f8;
                                }
                                r15.mo31804J();
                                C25555V.m31753f(str, numValueOf6, (InterfaceC21237p) objMo31795A4, r15);
                                r13 = r15;
                            }
                        }
                        str = strM3980a;
                        r16 = r12;
                        r15 = r17;
                        C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) r15.mo31835y(C5068n.f17224c)).f36376h), r15);
                        r13 = r15;
                        if (c3932d != null) {
                            Integer numValueOf7 = Integer.valueOf(iIntValue);
                            r15.mo31810P(1240289543);
                            boolean zMo31809O14 = r15.mo31809O(str);
                            if ((iIntValue2 & 112) == 32) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            zMo31797C = r15.mo31797C(c3932d) | zMo31809O14 | z15 | r15.mo31797C(r16);
                            objMo31795A4 = r15.mo31795A();
                            if (zMo31797C) {
                                C24606f0 c24606f9 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                r15.mo31830t(c24606f9);
                                objMo31795A4 = c24606f9;
                            } else {
                                C24606f0 c24606f10 = new C24606f0(str, iIntValue, r16, this.f49881d, null);
                                r15.mo31830t(c24606f10);
                                objMo31795A4 = c24606f10;
                            }
                            r15.mo31804J();
                            C25555V.m31753f(str, numValueOf7, (InterfaceC21237p) objMo31795A4, r15);
                            r13 = r15;
                        }
                    }
                }
                r13.mo31804J();
                Unit unit6 = Unit.f64582a;
            }
        }
        return Unit.f64582a;
    }
}
