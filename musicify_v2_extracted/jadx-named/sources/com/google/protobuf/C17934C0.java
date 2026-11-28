package com.google.protobuf;

import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17975a.a;
import com.google.protobuf.InterfaceC17994j0;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.protobuf.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17934C0<MType extends AbstractC17975a, BType extends AbstractC17975a.a, IType extends InterfaceC17994j0> implements AbstractC17975a.b {

    /* JADX INFO: renamed from: a */
    public AbstractC17975a.b f57109a;

    /* JADX INFO: renamed from: b */
    public BType f57110b;

    /* JADX INFO: renamed from: c */
    public MType f57111c;

    /* JADX INFO: renamed from: d */
    public boolean f57112d;

    public C17934C0(MType mtype, AbstractC17975a.b bVar, boolean z10) {
        Charset charset = C17949K.f57250a;
        mtype.getClass();
        this.f57111c = mtype;
        this.f57109a = bVar;
        this.f57112d = z10;
    }

    @Override // com.google.protobuf.AbstractC17975a.b
    /* JADX INFO: renamed from: a */
    public final void mo23145a() {
        m23152h();
    }

    /* JADX INFO: renamed from: b */
    public final MType m23146b() {
        this.f57112d = true;
        return (MType) m23149e();
    }

    /* JADX INFO: renamed from: c */
    public final void m23147c() {
        MType mtype = this.f57111c;
        this.f57111c = (MType) (mtype != null ? mtype.getDefaultInstanceForType() : this.f57110b.getDefaultInstanceForType());
        BType btype = this.f57110b;
        if (btype != null) {
            btype.dispose();
            this.f57110b = null;
        }
        m23152h();
        this.f57112d = true;
    }

    /* JADX INFO: renamed from: d */
    public final BType m23148d() {
        if (this.f57110b == null) {
            BType btype = (BType) this.f57111c.newBuilderForType(this);
            this.f57110b = btype;
            btype.mergeFrom(this.f57111c);
            this.f57110b.markClean();
        }
        return this.f57110b;
    }

    /* JADX INFO: renamed from: e */
    public final MType m23149e() {
        if (this.f57111c == null) {
            this.f57111c = (MType) this.f57110b.buildPartial();
        }
        return this.f57111c;
    }

    /* JADX INFO: renamed from: f */
    public final IType m23150f() {
        BType btype = this.f57110b;
        return btype != null ? btype : this.f57111c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m23151g(AbstractC17975a abstractC17975a) {
        if (this.f57110b == null) {
            InterfaceC17982d0 interfaceC17982d0 = this.f57111c;
            if (interfaceC17982d0 == interfaceC17982d0.getDefaultInstanceForType()) {
                this.f57111c = abstractC17975a;
            } else {
                m23148d().mergeFrom((InterfaceC17982d0) abstractC17975a);
            }
        } else {
            m23148d().mergeFrom((InterfaceC17982d0) abstractC17975a);
        }
        m23152h();
    }

    /* JADX INFO: renamed from: h */
    public final void m23152h() {
        AbstractC17975a.b bVar;
        if (this.f57110b != null) {
            this.f57111c = null;
        }
        if (!this.f57112d || (bVar = this.f57109a) == null) {
            return;
        }
        bVar.mo23145a();
        this.f57112d = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m23153i(AbstractC17975a abstractC17975a) {
        Charset charset = C17949K.f57250a;
        abstractC17975a.getClass();
        this.f57111c = abstractC17975a;
        BType btype = this.f57110b;
        if (btype != null) {
            btype.dispose();
            this.f57110b = null;
        }
        m23152h();
    }
}
