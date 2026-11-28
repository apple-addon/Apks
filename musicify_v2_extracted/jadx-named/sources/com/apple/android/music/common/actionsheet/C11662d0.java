package com.apple.android.music.common.actionsheet;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.SleepTimer;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p195J3.C2521r;
import p465W7.C7422d;
import p679hi.InterfaceC18961a;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/d0;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11662d0 extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ int f42123L = 0;

    /* JADX INFO: renamed from: H */
    public final C9163d0 f42124H;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a END_OF_CONTAINER;
        public static final a END_OF_ITEM;
        public static final a MIN_15;
        public static final a MIN_30;
        public static final a MIN_45;
        public static final a MIN_60;
        public static final a TIMER_OFF;
        private final long DURATION_MS_15MIN;
        private final long DURATION_MS_30MIN;
        private final long DURATION_MS_45MIN;
        private final long DURATION_MS_60MIN;
        private final Context context;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26158a extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 4) {
                    return "EndOfPlaylist";
                }
                return (numValueOf != null && numValueOf.intValue() == 3) ? "EndOfAlbum" : "EndOfContainer";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                String title;
                return (mediaEntity == null || (title = mediaEntity.getTitle()) == null) ? "" : title;
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 4) {
                    String string = m15912a().getString(R.string.sleeptimer_end_of_playlist);
                    C19981l.m26524f(string, "getString(...)");
                    return string;
                }
                if (numValueOf != null && numValueOf.intValue() == 3) {
                    String string2 = m15912a().getString(R.string.sleeptimer_end_of_album);
                    C19981l.m26524f(string2, "getString(...)");
                    return string2;
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                String string3 = m15912a().getString(R.string.sleeptimer_end_of_song);
                C19981l.m26524f(string3, "getString(...)");
                return string3;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x008b  */
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                String albumName;
                Attributes attributes;
                C7422d.c cVar;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                Objects.toString(mediaEntity);
                Integer numValueOf = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if ((numValueOf == null || numValueOf.intValue() != 4) && (numValueOf == null || numValueOf.intValue() != 3)) {
                    if (mediaEntity2 != null) {
                        mediaEntity2.getContentType();
                    }
                    SleepTimer.Companion companion = SleepTimer.INSTANCE;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setTimerEndofEntity(mediaEntity);
                    companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(this);
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_CONTAINER_SET, mo15918q(mediaEntity)));
                    return;
                }
                if (mediaEntity2 != null) {
                    mediaEntity2.getTitle();
                }
                if (mediaEntity2 == null || (albumName = mediaEntity2.getTitle()) == null) {
                    if (mediaEntity2 == null || mediaEntity2.getContentType() != 3) {
                        albumName = null;
                    } else {
                        Song song = mediaEntity instanceof Song ? (Song) mediaEntity : null;
                        if (song == null || (attributes = song.getAttributes()) == null) {
                            albumName = null;
                        } else {
                            albumName = attributes.getAlbumName();
                        }
                    }
                }
                SleepTimer.Companion companion2 = SleepTimer.INSTANCE;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                companion2.getInstance(AppleMusicApplication.C10541a.m15195c()).setTimerEndofEntity(mediaEntity2);
                companion2.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(this);
                if (albumName != null) {
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_CONTAINER_SET, albumName));
                    return;
                }
                C20390b c20390bM26863b = C20390b.m26863b();
                Integer numValueOf2 = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if (numValueOf2 != null && numValueOf2.intValue() == 4) {
                    cVar = C7422d.c.SLEEPTIMER_END_OF_PLAYLIST;
                } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                    cVar = C7422d.c.SLEEPTIMER_END_OF_ALBUM;
                } else {
                    if (mediaEntity2 != null) {
                        mediaEntity2.getContentType();
                    }
                    cVar = C7422d.c.SLEEPTIMER_END_OF_SONG;
                }
                c20390bM26863b.m26867f(new SnackBarEvent(cVar));
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "EndOfSong";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                String title;
                return (mediaEntity == null || (title = mediaEntity.getTitle()) == null) ? "" : title;
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    String string = m15912a().getString(R.string.sleeptimer_end_of_song);
                    C19981l.m26524f(string, "getString(...)");
                    return string;
                }
                if (numValueOf != null && numValueOf.intValue() == 27) {
                    String string2 = m15912a().getString(R.string.sleeptimer_end_of_episode);
                    C19981l.m26524f(string2, "getString(...)");
                    return string2;
                }
                if (numValueOf != null && numValueOf.intValue() == 33) {
                    String string3 = m15912a().getString(R.string.sleeptimer_end_of_show);
                    C19981l.m26524f(string3, "getString(...)");
                    return string3;
                }
                if (numValueOf == null || numValueOf.intValue() != 9) {
                    if (mediaEntity != null) {
                        mediaEntity.getContentType();
                    }
                    String string4 = m15912a().getString(R.string.sleeptimer_end_of_song);
                    C19981l.m26524f(string4, "getString(...)");
                    return string4;
                }
                RadioStation radioStation = mediaEntity instanceof RadioStation ? (RadioStation) mediaEntity : null;
                Attributes attributes = radioStation != null ? radioStation.getAttributes() : null;
                if (attributes == null) {
                    if (mediaEntity != null) {
                        mediaEntity.getContentType();
                    }
                    String string5 = m15912a().getString(R.string.sleeptimer_end_of_song);
                    C19981l.m26524f(string5, "getString(...)");
                    return string5;
                }
                if (attributes.getStreamingRadioSubType() != null && "EPISODE".equals(attributes.getStreamingRadioSubType())) {
                    String string6 = m15912a().getString(R.string.sleeptimer_end_of_episode);
                    C19981l.m26524f(string6, "getString(...)");
                    return string6;
                }
                Integer trackNumber = attributes.getTrackNumber();
                if (trackNumber == null || trackNumber.intValue() != -1) {
                    String string7 = m15912a().getString(R.string.sleeptimer_end_of_episode);
                    C19981l.m26524f(string7, "getString(...)");
                    return string7;
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                String string8 = m15912a().getString(R.string.sleeptimer_end_of_song);
                C19981l.m26524f(string8, "getString(...)");
                return string8;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
            
                if ("EPISODE".equals(null) != false) goto L35;
             */
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                C7422d.c cVar;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                Objects.toString(mediaEntity);
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if ((numValueOf == null || numValueOf.intValue() != 1) && ((numValueOf == null || numValueOf.intValue() != 33) && (numValueOf == null || numValueOf.intValue() != 27))) {
                    if (numValueOf == null || numValueOf.intValue() != 9) {
                        if (mediaEntity != null) {
                            mediaEntity.getContentType();
                        }
                    }
                    SleepTimer.Companion companion = SleepTimer.INSTANCE;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setTimerEndofEntity(mediaEntity);
                    companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(this);
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_CONTAINER_SET, mo15918q(mediaEntity)));
                    return;
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                String title = mediaEntity != null ? mediaEntity.getTitle() : null;
                SleepTimer.Companion companion2 = SleepTimer.INSTANCE;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                companion2.getInstance(AppleMusicApplication.C10541a.m15195c()).setTimerEndofEntity(mediaEntity);
                companion2.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(this);
                if (title == null) {
                    C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_CONTAINER_SET, title));
                } else {
                    C20390b c20390bM26863b = C20390b.m26863b();
                    Integer numValueOf2 = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                    if (numValueOf2 != null && numValueOf2.intValue() == 33) {
                        cVar = C7422d.c.SLEEPTIMER_END_OF_SHOW;
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                        cVar = C7422d.c.SLEEPTIMER_END_OF_SONG;
                    } else if (numValueOf2 != null && numValueOf2.intValue() == 27) {
                        cVar = C7422d.c.SLEEPTIMER_END_OF_EPISODE;
                    } else {
                        if (mediaEntity != null) {
                            mediaEntity.getContentType();
                        }
                        cVar = C7422d.c.SLEEPTIMER_END_OF_SONG;
                    }
                    c20390bM26863b.m26867f(cVar);
                }
                C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.SLEEPTIMER_CONTAINER_SET, title));
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "15min";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_snackbar_15_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_15_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.m15911t(this, m15913e());
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "30min";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_snackbar_30_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_30_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.m15911t(this, m15914g());
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "45min";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_snackbar_45_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_45_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.m15911t(this, m15915n());
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "1hour";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_snackbar_1_hour, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_60_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.m15911t(this, m15916o());
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$g */
        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends a {
            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: p */
            public final String mo15917p(MediaEntity mediaEntity) {
                return "TurnOff";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: q */
            public final String mo15918q(MediaEntity mediaEntity) {
                return "";
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: r */
            public final String mo15919r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                return C2521r.m4026e(R.string.sleeptimer_off, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.C11662d0.a
            /* JADX INFO: renamed from: s */
            public final void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                SleepTimer.Companion companion = SleepTimer.INSTANCE;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                companion.getInstance(AppleMusicApplication.C10541a.m15195c()).cleanup();
                companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(this);
            }
        }

        static {
            g gVar = new g("TIMER_OFF", 0);
            TIMER_OFF = gVar;
            c cVar = new c("MIN_15", 1);
            MIN_15 = cVar;
            d dVar = new d("MIN_30", 2);
            MIN_30 = dVar;
            e eVar = new e("MIN_45", 3);
            MIN_45 = eVar;
            f fVar = new f("MIN_60", 4);
            MIN_60 = fVar;
            b bVar = new b("END_OF_ITEM", 5);
            END_OF_ITEM = bVar;
            C26158a c26158a = new C26158a("END_OF_CONTAINER", 6);
            END_OF_CONTAINER = c26158a;
            a[] aVarArr = {gVar, cVar, dVar, eVar, fVar, bVar, c26158a};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public a(String str, int i10) {
            super(str, i10);
            this.DURATION_MS_15MIN = 900000L;
            this.DURATION_MS_30MIN = 1800000L;
            this.DURATION_MS_45MIN = 2700000L;
            this.DURATION_MS_60MIN = 3600000L;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            this.context = AppleMusicApplication.C10541a.m15193a();
        }

        /* JADX INFO: renamed from: t */
        public static void m15911t(a aVar, long j10) {
            SleepTimer.Companion companion = SleepTimer.INSTANCE;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setTimer(j10);
            companion.getInstance(AppleMusicApplication.C10541a.m15195c()).setCurrentlySelectedOption(aVar);
            C20390b.m26863b().m26867f(new SnackBarEvent(aVar.mo15918q(null)));
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final Context m15912a() {
            return this.context;
        }

        /* JADX INFO: renamed from: e */
        public final long m15913e() {
            return this.DURATION_MS_15MIN;
        }

        /* JADX INFO: renamed from: g */
        public final long m15914g() {
            return this.DURATION_MS_30MIN;
        }

        /* JADX INFO: renamed from: n */
        public final long m15915n() {
            return this.DURATION_MS_45MIN;
        }

        /* JADX INFO: renamed from: o */
        public final long m15916o() {
            return this.DURATION_MS_60MIN;
        }

        /* JADX INFO: renamed from: p */
        public abstract String mo15917p(MediaEntity mediaEntity);

        /* JADX INFO: renamed from: q */
        public abstract String mo15918q(MediaEntity mediaEntity);

        /* JADX INFO: renamed from: r */
        public abstract String mo15919r(MediaEntity mediaEntity);

        /* JADX INFO: renamed from: s */
        public abstract void mo15920s(MediaEntity mediaEntity, MediaEntity mediaEntity2);
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C11662d0.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ b f42126a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f42126a = bVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42126a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42127a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42127a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42127a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42128a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42128a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42128a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42130b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42130b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42130b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = C11662d0.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public C11662d0() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new c(new b()));
        this.f42124H = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SleepTimerViewModel.class), new d(interfaceC8534kM11030a), new e(interfaceC8534kM11030a), new f(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.sleep_timer_dialog_fragment, viewGroup, true, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        View view = viewDataBindingM11715d.f31017d;
        View viewFindViewById = view.findViewById(R.id.action_sheet_list);
        C19981l.m26524f(viewFindViewById, "findViewById(...)");
        C9163d0 c9163d0 = this.f42124H;
        ((SleepTimerViewModel) c9163d0.getValue()).parseArguments(getArguments());
        ((SleepTimerViewModel) c9163d0.getValue()).getEventsLiveData().observe(getViewLifecycleOwner(), new C11658b0(this, 0));
        final a[] aVarArrValues = a.values();
        SleepTimerViewModel sleepTimerViewModel = (SleepTimerViewModel) c9163d0.getValue();
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        final SleepTimerEpoxyController sleepTimerEpoxyController = new SleepTimerEpoxyController(sleepTimerViewModel, activityC9033tRequireActivity);
        ((EpoxyRecyclerView) viewFindViewById).setController(sleepTimerEpoxyController);
        sleepTimerEpoxyController.setData(aVarArrValues);
        SleepTimer.INSTANCE.getOnFinishLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.common.actionsheet.c0
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                sleepTimerEpoxyController.setData(aVarArrValues);
            }
        });
        return view;
    }
}
