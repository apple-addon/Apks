package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.Iterator;
import p149Gj.C1710a;

/* JADX INFO: renamed from: K2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataMigrationInitializer$Companion", m24904f = "DataMigrationInitializer.kt", m24905l = {42, 57}, m24906m = "runMigrations")
public final class C3121g<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Serializable f10103a;

    /* JADX INFO: renamed from: b */
    public Iterator f10104b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10105c;

    /* JADX INFO: renamed from: d */
    public int f10106d;

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10105c = obj;
        this.f10106d |= Integer.MIN_VALUE;
        return C1710a.m2891e(null, null, this);
    }
}
