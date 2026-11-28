package p255M2;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.content.SharedPreferences;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p215K2.C3123h;
import p215K2.InterfaceC3117e;
import p276N2.C3811h;
import p276N2.C3812i;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: M2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3596b<T> implements InterfaceC3117e<T> {

    /* JADX INFO: renamed from: a */
    public final C3812i f12106a;

    /* JADX INFO: renamed from: b */
    public final C3811h f12107b;

    /* JADX INFO: renamed from: c */
    public final Context f12108c;

    /* JADX INFO: renamed from: d */
    public final String f12109d;

    /* JADX INFO: renamed from: e */
    public final C8543t f12110e;

    /* JADX INFO: renamed from: f */
    public final Set<String> f12111f;

    /* JADX INFO: renamed from: M2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final boolean m5579a(Context context, String name) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: M2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.datastore.migrations.SharedPreferencesMigration", m24904f = "SharedPreferencesMigration.android.kt", m24905l = {C13449BR.fullName}, m24906m = "shouldMigrate")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C3596b f12112a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f12113b;

        /* JADX INFO: renamed from: d */
        public int f12115d;

        public b(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f12113b = obj;
            this.f12115d |= Integer.MIN_VALUE;
            return C3596b.this.mo4918f(null, this);
        }
    }

    public C3596b(InterfaceC21222a interfaceC21222a, Set set, C3812i c3812i, C3811h c3811h, Context context, String str) {
        this.f12106a = c3812i;
        this.f12107b = c3811h;
        this.f12108c = context;
        this.f12109d = str;
        this.f12110e = C8535l.m11031b(interfaceC21222a);
        this.f12111f = set == C3597c.f12116a ? null : C10083v.m14431Q0(set);
    }

    @Override // p215K2.InterfaceC3117e
    /* JADX INFO: renamed from: e */
    public final Unit mo4917e() throws IOException {
        Context context;
        String str;
        C8543t c8543t = this.f12110e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) c8543t.getValue()).edit();
        Set<String> set = this.f12111f;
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
        if (((SharedPreferences) c8543t.getValue()).getAll().isEmpty() && (context = this.f12108c) != null && (str = this.f12109d) != null) {
            a.m5579a(context, str);
        }
        if (set != null) {
            set.clear();
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p215K2.InterfaceC3117e
    /* JADX INFO: renamed from: f */
    public final Object mo4918f(T t9, Continuation<? super Boolean> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f12115d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f12115d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b((AbstractC18775c) continuation);
            }
        } else {
            bVar = new b((AbstractC18775c) continuation);
        }
        Object objInvoke = bVar.f12113b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f12115d;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            bVar.f12112a = this;
            bVar.f12115d = 1;
            objInvoke = this.f12106a.invoke(t9, bVar);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.f12112a;
            C8541r.m11034b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set<String> set = this.f12111f;
        C8543t c8543t = this.f12110e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) c8543t.getValue()).getAll();
            C19981l.m26524f(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            Set<String> set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) c8543t.getValue();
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

    @Override // p215K2.InterfaceC3117e
    /* JADX INFO: renamed from: g */
    public final Object mo4919g(Object obj, C3123h c3123h) {
        return this.f12107b.invoke(new C3598d((SharedPreferences) this.f12110e.getValue(), this.f12111f), obj, c3123h);
    }
}
