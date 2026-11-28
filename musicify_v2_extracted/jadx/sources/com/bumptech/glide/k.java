package com.bumptech.glide;

import F.C1093a;
import P0.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import com.apple.android.music.player.fragment.I0;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class k<TranscodeType> extends p015ad.a<k<TranscodeType>> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Context f52396W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final l f52397X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Class<TranscodeType> f52398Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final e f52399Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public m<?, ? super TranscodeType> f52400a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Object f52401b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ArrayList f52402c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public k<TranscodeType> f52403d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public k<TranscodeType> f52404e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f52405f0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f52406g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f52407h0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f52409b;

        static {
            int[] iArr = new int[g.values().length];
            f52409b = iArr;
            try {
                iArr[g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52409b[g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52409b[g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52409b[g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f52408a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f52408a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f52408a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f52408a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f52408a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f52408a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f52408a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f52408a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new p015ad.h().g(Kc.l.f10847b).v(g.LOW).A(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"CheckResult"})
    public k(c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        p015ad.h hVar;
        this.f52397X = lVar;
        this.f52398Y = cls;
        this.f52396W = context;
        C1093a c1093a = lVar.f52411a.f52346c.f52372f;
        m<?, ? super TranscodeType> mVar = (m) c1093a.get(cls);
        if (mVar == null) {
            for (Map.Entry entry : (C1093a.C0045a) c1093a.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (m) entry.getValue();
                }
            }
        }
        this.f52400a0 = mVar == null ? e.f52366k : mVar;
        this.f52399Z = cVar.f52346c;
        Iterator<p015ad.g<Object>> it = lVar.f52419j.iterator();
        while (it.hasNext()) {
            I((p015ad.g) it.next());
        }
        synchronized (lVar) {
            hVar = lVar.f52420k;
        }
        a(hVar);
    }

    public k<TranscodeType> I(p015ad.g<TranscodeType> gVar) {
        if (this.f28991Q) {
            return clone().I(gVar);
        }
        if (gVar != null) {
            if (this.f52402c0 == null) {
                this.f52402c0 = new ArrayList();
            }
            this.f52402c0.add(gVar);
        }
        x();
        return this;
    }

    @Override // p015ad.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> a(p015ad.a<?> aVar) {
        o.g(aVar);
        return (k) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p015ad.d K(Object obj, p037bd.i iVar, p015ad.f fVar, p015ad.e eVar, m mVar, g gVar, int i10, int i11, p015ad.a aVar, Executor executor) {
        p015ad.e eVar2;
        p015ad.e bVar;
        p015ad.a aVar2;
        p015ad.d iVar2;
        g gVar2;
        if (this.f52404e0 != null) {
            bVar = new p015ad.b(obj, eVar);
            eVar2 = bVar;
        } else {
            eVar2 = null;
            bVar = eVar;
        }
        k<TranscodeType> kVar = this.f52403d0;
        if (kVar == null) {
            Object obj2 = this.f52401b0;
            ArrayList arrayList = this.f52402c0;
            e eVar3 = this.f52399Z;
            Kc.m mVar2 = eVar3.f52373g;
            mVar.getClass();
            aVar2 = aVar;
            iVar2 = new p015ad.i(this.f52396W, eVar3, obj, obj2, this.f52398Y, aVar2, i10, i11, gVar, iVar, fVar, arrayList, bVar, mVar2, executor);
        } else {
            if (this.f52407h0) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            m mVar3 = kVar.f52405f0 ? mVar : kVar.f52400a0;
            if (p015ad.a.m(kVar.f28995a, 8)) {
                gVar2 = this.f52403d0.f28997c;
            } else {
                int i12 = a.f52409b[gVar.ordinal()];
                if (i12 == 1) {
                    gVar2 = g.NORMAL;
                } else if (i12 == 2) {
                    gVar2 = g.HIGH;
                } else {
                    if (i12 != 3 && i12 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.f28997c);
                    }
                    gVar2 = g.IMMEDIATE;
                }
            }
            g gVar3 = gVar2;
            k<TranscodeType> kVar2 = this.f52403d0;
            int i13 = kVar2.f29002h;
            int i14 = kVar2.f29001g;
            if (p103ed.l.i(i10, i11)) {
                k<TranscodeType> kVar3 = this.f52403d0;
                if (!p103ed.l.i(kVar3.f29002h, kVar3.f29001g)) {
                    i13 = aVar.f29002h;
                    i14 = aVar.f29001g;
                }
            }
            int i15 = i14;
            int i16 = i13;
            p015ad.j jVar = new p015ad.j(obj, bVar);
            Object obj3 = this.f52401b0;
            ArrayList arrayList2 = this.f52402c0;
            e eVar4 = this.f52399Z;
            Kc.m mVar4 = eVar4.f52373g;
            mVar.getClass();
            p015ad.i iVar3 = new p015ad.i(this.f52396W, eVar4, obj, obj3, this.f52398Y, aVar, i10, i11, gVar, iVar, fVar, arrayList2, jVar, mVar4, executor);
            this.f52407h0 = true;
            k<TranscodeType> kVar4 = this.f52403d0;
            p015ad.d dVarK = kVar4.K(obj, iVar, fVar, jVar, mVar3, gVar3, i16, i15, kVar4, executor);
            this.f52407h0 = false;
            jVar.f29048c = iVar3;
            jVar.f29049d = dVarK;
            aVar2 = aVar;
            iVar2 = jVar;
        }
        if (eVar2 == null) {
            return iVar2;
        }
        k<TranscodeType> kVar5 = this.f52404e0;
        int i17 = kVar5.f29002h;
        int i18 = kVar5.f29001g;
        if (p103ed.l.i(i10, i11)) {
            k<TranscodeType> kVar6 = this.f52404e0;
            if (!p103ed.l.i(kVar6.f29002h, kVar6.f29001g)) {
                i17 = aVar2.f29002h;
                i18 = aVar2.f29001g;
            }
        }
        k<TranscodeType> kVar7 = this.f52404e0;
        p015ad.b bVar2 = eVar2;
        p015ad.d dVarK2 = kVar7.K(obj, iVar, fVar, bVar2, kVar7.f52400a0, kVar7.f28997c, i17, i18, kVar7, executor);
        bVar2.f29009c = iVar2;
        bVar2.f29010d = dVarK2;
        return bVar2;
    }

    @Override // p015ad.a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> clone() {
        k<TranscodeType> kVar = (k) super.clone();
        kVar.f52400a0 = kVar.f52400a0.clone();
        if (kVar.f52402c0 != null) {
            kVar.f52402c0 = new ArrayList(kVar.f52402c0);
        }
        k<TranscodeType> kVar2 = kVar.f52403d0;
        if (kVar2 != null) {
            kVar.f52403d0 = kVar2.clone();
        }
        k<TranscodeType> kVar3 = kVar.f52404e0;
        if (kVar3 != null) {
            kVar.f52404e0 = kVar3.clone();
        }
        return kVar;
    }

    public k<TranscodeType> N(k<TranscodeType> kVar) {
        if (this.f28991Q) {
            return clone().N(kVar);
        }
        this.f52404e0 = kVar;
        x();
        return this;
    }

    public final void O(ImageView imageView) {
        p015ad.a aVarP;
        p037bd.i eVar;
        p103ed.l.a();
        o.g(imageView);
        if (!p015ad.a.m(this.f28995a, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) && this.l && imageView.getScaleType() != null) {
            switch (a.f52408a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarP = clone().p();
                    break;
                case 2:
                    aVarP = clone().q();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarP = clone().r();
                    break;
                case 6:
                    aVarP = clone().q();
                    break;
                default:
                    aVarP = this;
                    break;
            }
        } else {
            aVarP = this;
        }
        this.f52399Z.f52369c.getClass();
        Class<TranscodeType> cls = this.f52398Y;
        if (Bitmap.class.equals(cls)) {
            eVar = new p037bd.b(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            eVar = new p037bd.e(imageView);
        }
        P(eVar, null, aVarP, p103ed.e.f57228a);
    }

    public final void P(p037bd.i iVar, p015ad.f fVar, p015ad.a aVar, Executor executor) {
        o.g(iVar);
        if (!this.f52406g0) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        p015ad.d dVarK = K(new Object(), iVar, fVar, null, this.f52400a0, aVar.f28997c, aVar.f29002h, aVar.f29001g, aVar, executor);
        p015ad.d request = iVar.getRequest();
        if (dVarK.g(request) && (aVar.f29000f || !request.a())) {
            o.h(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.j();
            return;
        }
        this.f52397X.n(iVar);
        iVar.b(dVarK);
        l lVar = this.f52397X;
        synchronized (lVar) {
            lVar.f52416f.f26319a.add(iVar);
            Xc.k kVar = lVar.f52414d;
            kVar.f26303a.add(dVarK);
            if (kVar.f26305c) {
                dVarK.clear();
                Log.isLoggable("RequestTracker", 2);
                kVar.f26304b.add(dVarK);
            } else {
                dVarK.j();
            }
        }
    }

    public k Q(I0 i10) {
        if (this.f28991Q) {
            return clone().Q(i10);
        }
        this.f52402c0 = null;
        return I(i10);
    }

    public k<TranscodeType> R(Integer num) {
        PackageInfo packageInfo;
        k<TranscodeType> kVarU = U(num);
        Context context = this.f52396W;
        k<TranscodeType> kVarB = kVarU.B(context.getTheme());
        ConcurrentHashMap concurrentHashMap = p081dd.b.f56742a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = p081dd.b.f56742a;
        Ic.f fVar = (Ic.f) concurrentHashMap2.get(packageName);
        if (fVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                context.getPackageName();
                packageInfo = null;
            }
            p081dd.d dVar = new p081dd.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            Ic.f fVar2 = (Ic.f) concurrentHashMap2.putIfAbsent(packageName, dVar);
            fVar = fVar2 == null ? dVar : fVar2;
        }
        return kVarB.z(new p081dd.a(context.getResources().getConfiguration().uiMode & 48, fVar));
    }

    public k<TranscodeType> S(Object obj) {
        return U(obj);
    }

    public k<TranscodeType> T(String str) {
        return U(str);
    }

    public final k<TranscodeType> U(Object obj) {
        if (this.f28991Q) {
            return clone().U(obj);
        }
        this.f52401b0 = obj;
        this.f52406g0 = true;
        x();
        return this;
    }

    public k<TranscodeType> V(k<TranscodeType> kVar) {
        if (this.f28991Q) {
            return clone().V(kVar);
        }
        this.f52403d0 = kVar;
        x();
        return this;
    }

    @Override // p015ad.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (super.equals(kVar)) {
            return Objects.equals(this.f52398Y, kVar.f52398Y) && this.f52400a0.equals(kVar.f52400a0) && Objects.equals(this.f52401b0, kVar.f52401b0) && Objects.equals(this.f52402c0, kVar.f52402c0) && Objects.equals(this.f52403d0, kVar.f52403d0) && Objects.equals(this.f52404e0, kVar.f52404e0) && this.f52405f0 == kVar.f52405f0 && this.f52406g0 == kVar.f52406g0;
        }
        return false;
    }

    @Override // p015ad.a
    public final int hashCode() {
        return p103ed.l.g(this.f52406g0 ? 1 : 0, p103ed.l.g(this.f52405f0 ? 1 : 0, p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(super.hashCode(), this.f52398Y), this.f52400a0), this.f52401b0), this.f52402c0), this.f52403d0), this.f52404e0), null)));
    }
}
