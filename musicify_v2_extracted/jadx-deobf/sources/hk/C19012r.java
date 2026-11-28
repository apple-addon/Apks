package hk;

import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18808c;

/* JADX INFO: renamed from: hk.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19012r extends C19009o {

    /* JADX INFO: renamed from: c */
    public final AbstractC18808c f60931c;

    /* JADX INFO: renamed from: d */
    public int f60932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19012r(C18975H c18975h, AbstractC18808c json) {
        super(c18975h);
        C19981l.m26525g(json, "json");
        this.f60931c = json;
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: a */
    public final void mo25235a() {
        this.f60928b = true;
        this.f60932d++;
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: b */
    public final void mo25236b() {
        this.f60928b = false;
        m25242h("\n");
        int i10 = this.f60932d;
        for (int i11 = 0; i11 < i10; i11++) {
            m25242h(this.f60931c.f60460a.f60486f);
        }
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: c */
    public final void mo25237c() {
        if (this.f60928b) {
            this.f60928b = false;
        } else {
            mo25236b();
        }
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: k */
    public final void mo25245k() {
        m25239e(' ');
    }

    @Override // hk.C19009o
    /* JADX INFO: renamed from: l */
    public final void mo25246l() {
        this.f60932d--;
    }
}
