package M2;

import K2.C1580h;
import K2.InterfaceC1577e;
import N2.h;
import N2.i;
import android.content.Context;
import android.content.SharedPreferences;
import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p020ai.t;
import p042bi.v;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements InterfaceC1577e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f11965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f11969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<String> f11970f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final boolean a(Context context, String name) {
            l.g(context, "context");
            l.g(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: M2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", l = {BR.fullName}, m = "shouldMigrate")
    public static final class C0111b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f11971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f11972b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11974d;

        public C0111b(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f11972b = obj;
            this.f11974d |= Integer.MIN_VALUE;
            return b.this.f(null, this);
        }
    }

    public b(p308oi.a aVar, Set set, i iVar, h hVar, Context context, String str) {
        this.f11965a = iVar;
        this.f11966b = hVar;
        this.f11967c = context;
        this.f11968d = str;
        this.f11969e = p020ai.l.b(aVar);
        this.f11970f = set == c.f11975a ? null : v.Q0(set);
    }

    @Override // K2.InterfaceC1577e
    public final Unit e() throws IOException {
        Context context;
        String str;
        t tVar = this.f11969e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) tVar.getValue()).edit();
        Set<String> set = this.f11970f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (((SharedPreferences) tVar.getValue()).getAll().isEmpty() && (context = this.f11967c) != null && (str = this.f11968d) != null) {
            a.a(context, str);
        }
        if (set != null) {
            set.clear();
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // K2.InterfaceC1577e
    public final Object f(T t9, Continuation<? super Boolean> continuation) {
        C0111b c0111b;
        if (continuation instanceof C0111b) {
            c0111b = (C0111b) continuation;
            int i10 = c0111b.f11974d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0111b.f11974d = i10 - Integer.MIN_VALUE;
            } else {
                c0111b = new C0111b((p150gi.c) continuation);
            }
        } else {
            c0111b = new C0111b((p150gi.c) continuation);
        }
        Object objInvoke = c0111b.f11972b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0111b.f11974d;
        boolean z10 = true;
        if (i11 == 0) {
            r.b(objInvoke);
            c0111b.f11971a = this;
            c0111b.f11974d = 1;
            objInvoke = this.f11965a.invoke(t9, c0111b);
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0111b.f11971a;
            r.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set<String> set = this.f11970f;
        t tVar = this.f11969e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) tVar.getValue()).getAll();
            l.f(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            Set<String> set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) tVar.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // K2.InterfaceC1577e
    public final Object g(Object obj, C1580h c1580h) {
        return this.f11966b.invoke(new d((SharedPreferences) this.f11969e.getValue(), this.f11970f), obj, c1580h);
    }
}
