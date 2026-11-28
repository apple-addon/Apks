package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p170I.C2143r;
import p398T0.InterfaceC6251o;
import p438V0.C6997i0;
import p438V0.C7000k;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p920w0.C23998T1;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10957a1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40257a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40258b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40259c;

    public /* synthetic */ C10957a1(Object obj, int i10, Object obj2) {
        this.f40257a = i10;
        this.f40258b = obj;
        this.f40259c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f40257a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                ((InterfaceC6251o) this.f40258b).mo8556x(false);
                ((InterfaceC25617r0) this.f40259c).mo31949f(iIntValue);
                return Unit.f64582a;
            case 1:
                return EmojiGroupDao_Impl.update$lambda$3((EmojiGroupDao_Impl) this.f40258b, (EmojiGroup[]) this.f40259c, (InterfaceC21050a) obj);
            default:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                interfaceC7566c.mo10035Z1();
                C2098c<C7017y, C2143r> c2098c = ((C23998T1) this.f40259c).f80377a0;
                C19981l.m26522d(c2098c);
                InterfaceC7568e.m10036A(interfaceC7566c, (C7000k) this.f40258b, new C6997i0(c2098c.m3481d().f23614a), 0.0f, null, null, 0, 60);
                return Unit.f64582a;
        }
    }
}
