package p426uj;

import Ei.InterfaceC1072e;
import Ei.e0;
import Ei.g0;
import Hi.J;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p151gj.h;
import p408tj.c;
import p408tj.l;

/* JADX INFO: renamed from: uj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6318j extends AbstractC6310b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f77057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<g0> f77058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Collection<AbstractC6333z> f77059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6318j(J j10, List list, Collection collection, c cVar) {
        super((l) cVar);
        if (list == null) {
            o(1);
            throw null;
        }
        if (collection == null) {
            o(2);
            throw null;
        }
        if (cVar == null) {
            o(3);
            throw null;
        }
        this.f77057c = j10;
        this.f77058d = Collections.unmodifiableList(new ArrayList(list));
        this.f77059e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void o(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS;
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p426uj.Y
    public final boolean e() {
        return true;
    }

    @Override // p426uj.AbstractC6314f
    public final Collection<AbstractC6333z> g() {
        Collection<AbstractC6333z> collection = this.f77059e;
        if (collection != null) {
            return collection;
        }
        o(6);
        throw null;
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        List<g0> list = this.f77058d;
        if (list != null) {
            return list;
        }
        o(4);
        throw null;
    }

    @Override // p426uj.AbstractC6314f
    public final e0 k() {
        return e0.a.f3436a;
    }

    @Override // p426uj.AbstractC6310b
    /* JADX INFO: renamed from: p */
    public final InterfaceC1072e d() {
        J j10 = this.f77057c;
        if (j10 != null) {
            return j10;
        }
        o(5);
        throw null;
    }

    public final String toString() {
        return h.g(this.f77057c).f56900a;
    }
}
