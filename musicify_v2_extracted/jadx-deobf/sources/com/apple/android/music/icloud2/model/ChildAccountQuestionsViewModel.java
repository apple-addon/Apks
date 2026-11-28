package com.apple.android.music.icloud2.model;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.storeapi.model.responses.icloud.Question;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "", "loadQuestions", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "onLoadFailed", "()V", "", "slot", "questionId", "selectQuestion", "(II)V", "", "answer", "setAnswer", "(ILjava/lang/String;)V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "validate", "()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;", "applyTo", "LQj/j0;", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "", "hasLoaded", "Z", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountQuestionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int MIN_ANSWER_LENGTH = 3;
    public static final int QUESTION_COUNT = 3;
    private static final String TAG = "ChildAccountQuestionsViewModel";
    private final InterfaceC4871j0<C12537b> _state;
    private boolean hasLoaded;
    private final InterfaceC4899x0<C12537b> state;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12537b {

        /* JADX INFO: renamed from: a */
        public final List<List<Question>> f44705a;

        /* JADX INFO: renamed from: b */
        public final List<Integer> f44706b;

        /* JADX INFO: renamed from: c */
        public final List<String> f44707c;

        /* JADX INFO: renamed from: d */
        public final boolean f44708d;

        public C12537b() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C12537b m16393a(C12537b c12537b, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i10) {
            List<List<Question>> questionChoices = arrayList;
            if ((i10 & 1) != 0) {
                questionChoices = c12537b.f44705a;
            }
            List<Integer> selectedQuestionIds = arrayList2;
            if ((i10 & 2) != 0) {
                selectedQuestionIds = c12537b.f44706b;
            }
            List<String> answers = arrayList3;
            if ((i10 & 4) != 0) {
                answers = c12537b.f44707c;
            }
            boolean z10 = (i10 & 8) != 0 ? c12537b.f44708d : false;
            c12537b.getClass();
            C19981l.m26525g(questionChoices, "questionChoices");
            C19981l.m26525g(selectedQuestionIds, "selectedQuestionIds");
            C19981l.m26525g(answers, "answers");
            return new C12537b(questionChoices, selectedQuestionIds, answers, z10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12537b)) {
                return false;
            }
            C12537b c12537b = (C12537b) obj;
            return C19981l.m26521c(this.f44705a, c12537b.f44705a) && C19981l.m26521c(this.f44706b, c12537b.f44706b) && C19981l.m26521c(this.f44707c, c12537b.f44707c) && this.f44708d == c12537b.f44708d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f44708d) + C1363i.m2293d(C1363i.m2293d(this.f44705a.hashCode() * 31, 31, this.f44706b), 31, this.f44707c);
        }

        public final String toString() {
            return "QuestionsUiState(questionChoices=" + this.f44705a + ", selectedQuestionIds=" + this.f44706b + ", answers=" + this.f44707c + ", isLoading=" + this.f44708d + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C12537b(List<? extends List<Question>> list, List<Integer> list2, List<String> list3, boolean z10) {
            this.f44705a = list;
            this.f44706b = list2;
            this.f44707c = list3;
            this.f44708d = z10;
        }

        public /* synthetic */ C12537b(int i10) {
            C10085x c10085x = C10085x.f36819a;
            ArrayList arrayList = new ArrayList(3);
            for (int i11 = 0; i11 < 3; i11++) {
                arrayList.add(null);
            }
            ArrayList arrayList2 = new ArrayList(3);
            for (int i12 = 0; i12 < 3; i12++) {
                arrayList2.add("");
            }
            this(c10085x, arrayList, arrayList2, true);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12538c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12538c[] $VALUES;
        public static final EnumC12538c ANSWER_TOO_SHORT;
        public static final EnumC12538c DUPLICATE_ANSWERS;
        public static final EnumC12538c QUESTION_NOT_CHOSEN;

        static {
            EnumC12538c enumC12538c = new EnumC12538c("QUESTION_NOT_CHOSEN", 0);
            QUESTION_NOT_CHOSEN = enumC12538c;
            EnumC12538c enumC12538c2 = new EnumC12538c("ANSWER_TOO_SHORT", 1);
            ANSWER_TOO_SHORT = enumC12538c2;
            EnumC12538c enumC12538c3 = new EnumC12538c("DUPLICATE_ANSWERS", 2);
            DUPLICATE_ANSWERS = enumC12538c3;
            EnumC12538c[] enumC12538cArr = {enumC12538c, enumC12538c2, enumC12538c3};
            $VALUES = enumC12538cArr;
            $ENTRIES = C17167h0.m21477e(enumC12538cArr);
        }

        public EnumC12538c() {
            throw null;
        }

        public static EnumC12538c valueOf(String str) {
            return (EnumC12538c) Enum.valueOf(EnumC12538c.class, str);
        }

        public static EnumC12538c[] values() {
            return (EnumC12538c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$loadQuestions$1", m24904f = "ChildAccountQuestionsViewModel.kt", m24905l = {54}, m24906m = "invokeSuspend")
    public static final class C12539d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44709a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44710b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ChildAccountQuestionsViewModel f44711c;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ChildAccountQuestionsViewModel f44712a;

            public a(ChildAccountQuestionsViewModel childAccountQuestionsViewModel) {
                this.f44712a = childAccountQuestionsViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                C12537b c12537b;
                ArrayList arrayList;
                SecurityQuestionsResponse securityQuestionsResponse = (SecurityQuestionsResponse) obj;
                List<Question> questions = securityQuestionsResponse != null ? securityQuestionsResponse.getQuestions() : null;
                C10085x c10085x = C10085x.f36819a;
                if (questions == null) {
                    questions = c10085x;
                }
                ArrayList arrayListM14444Z = C10083v.m14444Z(questions);
                String unused = ChildAccountQuestionsViewModel.TAG;
                arrayListM14444Z.size();
                InterfaceC4871j0 interfaceC4871j0 = this.f44712a._state;
                do {
                    value = interfaceC4871j0.getValue();
                    c12537b = (C12537b) value;
                    int i10 = 0;
                    if (arrayListM14444Z.isEmpty()) {
                        arrayList = new ArrayList(3);
                        while (i10 < 3) {
                            arrayList.add(c10085x);
                            i10++;
                        }
                    } else {
                        int size = arrayListM14444Z.size() / 3;
                        if (size == 0) {
                            arrayList = new ArrayList(3);
                            while (i10 < 3) {
                                arrayList.add(arrayListM14444Z);
                                i10++;
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList(3);
                            while (i10 < 3) {
                                int i11 = i10 * size;
                                arrayList2.add(arrayListM14444Z.subList(i11, i10 == 2 ? arrayListM14444Z.size() : i11 + size));
                                i10++;
                            }
                            arrayList = arrayList2;
                        }
                    }
                } while (!interfaceC4871j0.compareAndSet(value, C12537b.m16393a(c12537b, arrayList, null, null, 6)));
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12539d(FamilyViewModel familyViewModel, ChildAccountQuestionsViewModel childAccountQuestionsViewModel, Continuation<? super C12539d> continuation) {
            super(2, continuation);
            this.f44710b = familyViewModel;
            this.f44711c = childAccountQuestionsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12539d(this.f44710b, this.f44711c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12539d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44709a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<SecurityQuestionsResponse> childSecurityQuestions = this.f44710b.getChildSecurityQuestions();
                a aVar = new a(this.f44711c);
                this.f44709a = 1;
                if (childSecurityQuestions.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChildAccountQuestionsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C12537b(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
    }

    public final void applyTo(FamilyViewModel familyViewModel) {
        C19981l.m26525g(familyViewModel, "familyViewModel");
        C12537b value = this._state.getValue();
        ChildAccount childAccountToCreate = familyViewModel.getChildAccountToCreate();
        if (childAccountToCreate != null) {
            Integer num = (Integer) C10083v.m14449e0(0, value.f44706b);
            childAccountToCreate.securityQuestionSelector1 = num != null ? num.toString() : null;
            List<Integer> list = value.f44706b;
            Integer num2 = (Integer) C10083v.m14449e0(1, list);
            childAccountToCreate.securityQuestionSelector2 = num2 != null ? num2.toString() : null;
            Integer num3 = (Integer) C10083v.m14449e0(2, list);
            childAccountToCreate.securityQuestionSelector3 = num3 != null ? num3.toString() : null;
            List<String> list2 = value.f44707c;
            childAccountToCreate.securityAnswerField1 = (String) C10083v.m14449e0(0, list2);
            childAccountToCreate.securityAnswerField2 = (String) C10083v.m14449e0(1, list2);
            childAccountToCreate.securityAnswerField3 = (String) C10083v.m14449e0(2, list2);
        }
    }

    public final InterfaceC4899x0<C12537b> getState() {
        return this.state;
    }

    public final void loadQuestions(FamilyViewModel familyViewModel) {
        C19981l.m26525g(familyViewModel, "familyViewModel");
        if (this.hasLoaded) {
            return;
        }
        this.hasLoaded = true;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12539d(familyViewModel, this, null), 3);
    }

    public final void onLoadFailed() {
        C12537b value;
        InterfaceC4871j0<C12537b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C12537b.m16393a(value, null, null, null, 7)));
    }

    public final void selectQuestion(int slot, int questionId) {
        C12537b value;
        C12537b c12537b;
        InterfaceC4871j0<C12537b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c12537b = value;
        } while (!interfaceC4871j0.compareAndSet(value, C12537b.m16393a(c12537b, null, C12960X0.m16701b(c12537b.f44706b, slot, Integer.valueOf(questionId)), null, 13)));
    }

    public final void setAnswer(int slot, String answer) {
        C12537b value;
        C12537b c12537b;
        C19981l.m26525g(answer, "answer");
        InterfaceC4871j0<C12537b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c12537b = value;
        } while (!interfaceC4871j0.compareAndSet(value, C12537b.m16393a(c12537b, null, null, C12960X0.m16701b(c12537b.f44707c, slot, answer), 11)));
    }

    public final EnumC12538c validate() {
        C12537b value = this._state.getValue();
        List<Integer> list = value.f44706b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    return EnumC12538c.QUESTION_NOT_CHOSEN;
                }
            }
        }
        List<String> list2 = value.f44707c;
        List<String> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).length() < 3) {
                    return EnumC12538c.ANSWER_TOO_SHORT;
                }
            }
        }
        if (C10083v.m14438U(list2).size() != list2.size()) {
            return EnumC12538c.DUPLICATE_ANSWERS;
        }
        return null;
    }
}
