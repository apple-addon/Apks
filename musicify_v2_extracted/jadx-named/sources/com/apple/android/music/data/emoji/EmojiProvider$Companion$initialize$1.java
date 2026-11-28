package com.apple.android.music.data.emoji;

import ai.C8541r;
import com.apple.android.music.data.emoji.repository.EmojiRepository;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1", m24904f = "EmojiProvider.kt", m24905l = {C13449BR.heroOverlayTitle, C13449BR.hideDescription, C13449BR.hideDivider, 172, C13449BR.hideSeparator, C13449BR.highlightScale}, m24906m = "invokeSuspend")
public final class EmojiProvider$Companion$initialize$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ EmojiRepository $emojiRepository;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiProvider$Companion$initialize$1(EmojiRepository emojiRepository, Continuation<? super EmojiProvider$Companion$initialize$1> continuation) {
        super(2, continuation);
        this.$emojiRepository = emojiRepository;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmojiProvider$Companion$initialize$1(this.$emojiRepository, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((EmojiProvider$Companion$initialize$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[PHI: r5
      0x0081: PHI (r5v15 java.lang.Object) = (r5v14 java.lang.Object), (r5v0 java.lang.Object) binds: [B:27:0x007e, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        if (r5 == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        if (r5.importEmojis(false, r4) == r0) goto L38;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EmojiRepository emojiRepository;
        Object objM25682g;
        boolean zBooleanValue;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (this.label) {
            case 0:
                C8541r.m11034b(obj);
                C19422c c19422c = C19422c.f62311a;
                this.label = 1;
                c19422c.getClass();
                obj = C19422c.m25780f().m25681f(C19422c.f62290F, this);
                if (obj != enumC18475a) {
                    if (!C19981l.m26521c(obj, Boolean.FALSE)) {
                        String unused = EmojiProvider.TAG;
                        emojiRepository = this.$emojiRepository;
                        this.label = 2;
                        if (emojiRepository.importEmojis(true, this) != enumC18475a) {
                            C19422c c19422c2 = C19422c.f62311a;
                            this.label = 3;
                            c19422c2.getClass();
                            objM25682g = C19422c.m25780f().m25682g(C19422c.f62290F, Boolean.FALSE, this);
                            if (objM25682g != enumC18475a) {
                                objM25682g = Unit.f64582a;
                            }
                            if (objM25682g != enumC18475a) {
                                EmojiRepository emojiRepository2 = this.$emojiRepository;
                                this.label = 4;
                                obj = emojiRepository2.isLastEmojiFetchComplete(this);
                                if (obj != enumC18475a) {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    if (zBooleanValue) {
                                        String unused2 = EmojiProvider.TAG;
                                        EmojiRepository emojiRepository3 = this.$emojiRepository;
                                        this.label = 6;
                                    } else {
                                        EmojiRepository emojiRepository4 = this.$emojiRepository;
                                        this.Z$0 = zBooleanValue;
                                        this.label = 5;
                                        obj = emojiRepository4.isEmojiAvailableLocally(this);
                                    }
                                }
                            }
                        }
                    } else {
                        EmojiRepository emojiRepository5 = this.$emojiRepository;
                        this.label = 4;
                        obj = emojiRepository5.isLastEmojiFetchComplete(this);
                        if (obj != enumC18475a) {
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (zBooleanValue) {
                                String unused3 = EmojiProvider.TAG;
                                EmojiRepository emojiRepository6 = this.$emojiRepository;
                                this.label = 6;
                            } else {
                                EmojiRepository emojiRepository7 = this.$emojiRepository;
                                this.Z$0 = zBooleanValue;
                                this.label = 5;
                                obj = emojiRepository7.isEmojiAvailableLocally(this);
                            }
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 1:
                C8541r.m11034b(obj);
                if (!C19981l.m26521c(obj, Boolean.FALSE)) {
                    String unused4 = EmojiProvider.TAG;
                    emojiRepository = this.$emojiRepository;
                    this.label = 2;
                    if (emojiRepository.importEmojis(true, this) != enumC18475a) {
                        C19422c c19422c3 = C19422c.f62311a;
                        this.label = 3;
                        c19422c3.getClass();
                        objM25682g = C19422c.m25780f().m25682g(C19422c.f62290F, Boolean.FALSE, this);
                        if (objM25682g != enumC18475a) {
                            objM25682g = Unit.f64582a;
                        }
                        if (objM25682g != enumC18475a) {
                            EmojiRepository emojiRepository8 = this.$emojiRepository;
                            this.label = 4;
                            obj = emojiRepository8.isLastEmojiFetchComplete(this);
                            if (obj != enumC18475a) {
                                zBooleanValue = ((Boolean) obj).booleanValue();
                                if (zBooleanValue) {
                                    String unused5 = EmojiProvider.TAG;
                                    EmojiRepository emojiRepository9 = this.$emojiRepository;
                                    this.label = 6;
                                } else {
                                    EmojiRepository emojiRepository10 = this.$emojiRepository;
                                    this.Z$0 = zBooleanValue;
                                    this.label = 5;
                                    obj = emojiRepository10.isEmojiAvailableLocally(this);
                                }
                            }
                        }
                    }
                    break;
                } else {
                    EmojiRepository emojiRepository11 = this.$emojiRepository;
                    this.label = 4;
                    obj = emojiRepository11.isLastEmojiFetchComplete(this);
                    if (obj != enumC18475a) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (zBooleanValue) {
                            String unused6 = EmojiProvider.TAG;
                            EmojiRepository emojiRepository12 = this.$emojiRepository;
                            this.label = 6;
                        } else {
                            EmojiRepository emojiRepository13 = this.$emojiRepository;
                            this.Z$0 = zBooleanValue;
                            this.label = 5;
                            obj = emojiRepository13.isEmojiAvailableLocally(this);
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 2:
                C8541r.m11034b(obj);
                C19422c c19422c4 = C19422c.f62311a;
                this.label = 3;
                c19422c4.getClass();
                objM25682g = C19422c.m25780f().m25682g(C19422c.f62290F, Boolean.FALSE, this);
                if (objM25682g != enumC18475a) {
                    objM25682g = Unit.f64582a;
                }
                if (objM25682g != enumC18475a) {
                    EmojiRepository emojiRepository14 = this.$emojiRepository;
                    this.label = 4;
                    obj = emojiRepository14.isLastEmojiFetchComplete(this);
                    if (obj != enumC18475a) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (zBooleanValue) {
                            String unused7 = EmojiProvider.TAG;
                            EmojiRepository emojiRepository15 = this.$emojiRepository;
                            this.label = 6;
                        } else {
                            EmojiRepository emojiRepository16 = this.$emojiRepository;
                            this.Z$0 = zBooleanValue;
                            this.label = 5;
                            obj = emojiRepository16.isEmojiAvailableLocally(this);
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 3:
                C8541r.m11034b(obj);
                EmojiRepository emojiRepository17 = this.$emojiRepository;
                this.label = 4;
                obj = emojiRepository17.isLastEmojiFetchComplete(this);
                if (obj != enumC18475a) {
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (zBooleanValue) {
                        String unused8 = EmojiProvider.TAG;
                        EmojiRepository emojiRepository18 = this.$emojiRepository;
                        this.label = 6;
                    } else {
                        EmojiRepository emojiRepository19 = this.$emojiRepository;
                        this.Z$0 = zBooleanValue;
                        this.label = 5;
                        obj = emojiRepository19.isEmojiAvailableLocally(this);
                    }
                    break;
                }
                return enumC18475a;
            case 4:
                C8541r.m11034b(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    EmojiRepository emojiRepository110 = this.$emojiRepository;
                    this.Z$0 = zBooleanValue;
                    this.label = 5;
                    obj = emojiRepository110.isEmojiAvailableLocally(this);
                    break;
                } else {
                    String unused9 = EmojiProvider.TAG;
                    EmojiRepository emojiRepository111 = this.$emojiRepository;
                    this.label = 6;
                    break;
                }
                return enumC18475a;
            case 5:
                C8541r.m11034b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    String unused10 = EmojiProvider.TAG;
                    EmojiRepository emojiRepository112 = this.$emojiRepository;
                    this.label = 6;
                    break;
                }
                this.$emojiRepository.ensureEmojiWorkerIsRunning();
                EmojiProvider.providerStatus.postValue(new Integer(2));
                return Unit.f64582a;
            case 6:
                C8541r.m11034b(obj);
                this.$emojiRepository.ensureEmojiWorkerIsRunning();
                EmojiProvider.providerStatus.postValue(new Integer(2));
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
