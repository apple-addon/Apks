package p542a3;

import android.content.Intent;
import android.os.Bundle;
import p500Y2.AbstractC7898c;
import p500Y2.C7901f;
import p500Y2.InterfaceC7902g;

/* JADX INFO: renamed from: a3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8400m implements InterfaceC7902g {

    /* JADX INFO: renamed from: a */
    public final Intent f29155a;

    /* JADX INFO: renamed from: b */
    public final C7901f f29156b;

    public C8400m(Intent intent, C7901f c7901f) {
        this.f29155a = intent;
        this.f29156b = c7901f;
    }

    @Override // p500Y2.InterfaceC7902g
    /* JADX INFO: renamed from: a */
    public final Bundle mo10369a() {
        return null;
    }

    @Override // p500Y2.InterfaceC7902g
    public final AbstractC7898c getParameters() {
        return this.f29156b;
    }
}
