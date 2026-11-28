package com.apple.android.music.collection.mediaapi.fragment;

import I.C1231c;
import T0.InterfaceC2347o;
import V0.C2545k;
import V0.C2558y;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import kotlin.Unit;
import p506z0.InterfaceC6996r0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3266a1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39083c;

    public /* synthetic */ C3266a1(Object obj, int i10, Object obj2) {
        this.f39081a = i10;
        this.f39082b = obj;
        this.f39083c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f39081a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                ((InterfaceC2347o) this.f39082b).x(false);
                ((InterfaceC6996r0) this.f39083c).f(iIntValue);
                return Unit.f62964a;
            case 1:
                return EmojiGroupDao_Impl.update$lambda$3((EmojiGroupDao_Impl) this.f39082b, (EmojiGroup[]) this.f39083c, (p295o5.a) obj);
            default:
                X0.c cVar = (X0.c) obj;
                cVar.Z1();
                C1231c<C2558y, I.r> c1231c = ((p446w0.T1) this.f39083c).f78595a0;
                kotlin.jvm.internal.l.d(c1231c);
                X0.e.A(cVar, (C2545k) this.f39082b, new V0.i0(c1231c.d().f23313a), 0.0f, null, null, 0, 60);
                return Unit.f62964a;
        }
    }
}
